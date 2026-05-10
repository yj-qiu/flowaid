package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.model.component.Literal;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.definition.EnumFile;
import com.flowaid.core.dsl.model.type.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Set;

/**
 * 默认值类型校验器。
 *
 * <h2>校验内容</h2>
 * <ul>
 *   <li>字段/参数的默认值类型必须与目标类型匹配</li>
 *   <li>Primitive 类型默认值格式及范围校验</li>
 *   <li>Entity/Enum 类型不能有默认值</li>
 *   <li>Generic 类型不能有默认值</li>
 * </ul>
 *
 * <h2>支持的类型及格式</h2>
 * <ul>
 *   <li>String - 字符串字面量（带引号）</li>
 *   <li>Long - 64位有符号整数</li>
 *   <li>Integer - 32位有符号整数</li>
 *   <li>Boolean - true/false</li>
 *   <li>Double - 64位IEEE 754浮点数</li>
 *   <li>Float - 32位IEEE 754浮点数</li>
 *   <li>BigDecimal - 任意精度</li>
 *   <li>LocalDate - 日期格式：yyyy-MM-dd</li>
 *   <li>LocalDateTime - 日期时间格式：yyyy-MM-ddTHH:mm:ss</li>
 *   <li>LocalTime - 时间格式：HH:mm:ss</li>
 *   <li>Date - 日期格式：yyyy-MM-dd</li>
 *   <li>Object - 任意对象（不支持默认值）</li>
 * </ul>
 */
public class DefaultValueTypeValidator implements Validator {

    private static final Set<String> DATE_TYPES = Set.of("LocalDate", "LocalDateTime", "LocalTime", "Date");

    private static final DateTimeFormatter LOCAL_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter LOCAL_DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final DateTimeFormatter LOCAL_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Override
    public String name() {
        return "DefaultValueTypeValidator";
    }

    @Override
    public void onEvent(ValidatingEvent event, ValidatingContext context) {
        if (event instanceof ValidatingEvent.DefaultValueAnalyzed e) {
            validate(e.literal(), e.targetType(), context);
        }
    }

    private void validate(Literal literal, Type targetType, ValidatingContext context) {
        if (literal == null || targetType == null) {
            return;
        }

        if (literal.enumFile() != null && literal.enumFile().isResolved()) {
            return;
        }

        String value = literal.value();
        if (value == null) {
            return;
        }

        if (targetType instanceof PrimitiveType pt) {
            validatePrimitiveDefault(value, pt.getTypeName(), literal, context);
        } else if (targetType instanceof DefinedType dt) {
            var ref = dt.reference();
            if (ref == null || !ref.isResolved()) {
                return;
            }
            Node target = ref.target();
            if (target instanceof EntityFile || target instanceof EnumFile) {
                context.addError(
                        "Default value cannot be assigned to entity/enum type",
                        literal.range(),
                        literal.fileMeta()
                );
            }
        } else if (targetType instanceof EntityType || targetType instanceof EnumType) {
            context.addError(
                    "Default value cannot be assigned to entity/enum type",
                    literal.range(),
                    literal.fileMeta()
            );
        } else if (targetType instanceof ListSetType || targetType instanceof MapType) {
            context.addError(
                    "Default value cannot be assigned to generic type",
                    literal.range(),
                    literal.fileMeta()
            );
        }
    }

    private void validatePrimitiveDefault(String value, String typeName, Literal literal, ValidatingContext context) {
        String error = switch (typeName) {
            case "String" -> validateString(value);
            case "Long" -> validateLong(value);
            case "Integer" -> validateInteger(value);
            case "Boolean" -> validateBoolean(value);
            case "Double" -> validateDouble(value);
            case "Float" -> validateFloat(value);
            case "BigDecimal" -> validateBigDecimal(value);
            default -> validateDateTime(value, typeName);
        };

        if (error != null) {
            context.addError(error, literal.range(), literal.fileMeta());
        }
    }

    private String validateString(String value) {
        if (isStringLiteral(value)) {
            return null;
        }
        return "String value must be a quoted literal, got: " + value;
    }

    private String validateLong(String value) {
        String error = null;
        try {
            Long.parseLong(value);
        } catch (NumberFormatException e) {
            error = "Invalid Long value: " + value + ". Must be a 64-bit integer.";
        }
        return error;
    }

    private String validateInteger(String value) {
        String error = null;
        try {
            Integer.parseInt(value);
        } catch (NumberFormatException e) {
            error = "Invalid Integer value: " + value + ". Must be a 32-bit integer (-2,147,483,648 to 2,147,483,647).";
        }
        return error;
    }

    private String validateBoolean(String value) {
        if (value.equals("true") || value.equals("false")) {
            return null;
        }
        return "Invalid Boolean value: " + value + ". Must be 'true' or 'false'.";
    }

    private String validateDouble(String value) {
        String error = null;
        try {
            Double.parseDouble(value);
        } catch (NumberFormatException e) {
            error = "Invalid Double value: " + value;
        }
        return error;
    }

    private String validateFloat(String value) {
        String error = null;
        try {
            float parsed = Float.parseFloat(value);
            if (Float.isInfinite(parsed)) {
                error = "Invalid Float value: " + value + ". Result is infinite.";
            } else if (Float.isNaN(parsed)) {
                error = "Invalid Float value: " + value + ". Result is NaN.";
            }
        } catch (NumberFormatException e) {
            error = "Invalid Float value: " + value;
        }
        return error;
    }

    private String validateBigDecimal(String value) {
        String error = null;
        try {
            new BigDecimal(value);
        } catch (NumberFormatException e) {
            error = "Invalid BigDecimal value: " + value;
        }
        return error;
    }

    private String validateDateTime(String value, String typeName) {
        if (!DATE_TYPES.contains(typeName)) {
            return "Unsupported type for default value validation: " + typeName;
        }

        if (!isStringLiteral(value)) {
            return typeName + " value must be a quoted literal, got: " + value;
        }

        String unquoted = unquote(value);
        return switch (typeName) {
            case "LocalDate" -> validateLocalDate(unquoted);
            case "LocalDateTime" -> validateLocalDateTime(unquoted);
            case "LocalTime" -> validateLocalTime(unquoted);
            case "Date" -> validateDate(unquoted);
            default -> null;
        };
    }

    private String validateLocalDate(String value) {
        String error = null;
        try {
            LocalDate.parse(value, LOCAL_DATE_FORMAT);
        } catch (DateTimeParseException e) {
            error = "Invalid LocalDate value: " + value + ". Expected format: yyyy-MM-dd";
        }
        return error;
    }

    private String validateLocalDateTime(String value) {
        String error = null;
        try {
            LocalDateTime.parse(value, LOCAL_DATE_TIME_FORMAT);
        } catch (DateTimeParseException e) {
            error = "Invalid LocalDateTime value: " + value + ". Expected format: yyyy-MM-dd'T'HH:mm:ss";
        }
        return error;
    }

    private String validateLocalTime(String value) {
        String error = null;
        try {
            LocalTime.parse(value, LOCAL_TIME_FORMAT);
        } catch (DateTimeParseException e) {
            error = "Invalid LocalTime value: " + value + ". Expected format: HH:mm:ss";
        }
        return error;
    }

    private String validateDate(String value) {
        return validateLocalDate(value);
    }

    private boolean isStringLiteral(String value) {
        if (value == null || value.length() < 2) {
            return false;
        }
        char first = value.charAt(0);
        char last = value.charAt(value.length() - 1);
        if ((first == '"' && last == '"') || (first == '\'' && last == '\'')) {
            return isProperlyQuoted(value, first);
        }
        return false;
    }

    private boolean isProperlyQuoted(String value, char quoteChar) {
        int backslashCount = 0;
        for (int i = value.length() - 2; i >= 0; i--) {
            if (value.charAt(i) == '\\') {
                backslashCount++;
            } else {
                break;
            }
        }
        return backslashCount % 2 == 0;
    }

    private String unquote(String value) {
        if (value.length() >= 2) {
            return value.substring(1, value.length() - 1);
        }
        return value;
    }
}