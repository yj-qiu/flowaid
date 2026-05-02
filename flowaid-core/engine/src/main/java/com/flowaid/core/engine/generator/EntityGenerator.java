package com.flowaid.core.engine.generator;

import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.dsl.model.definition.EnumFile;
import com.flowaid.core.dsl.model.type.EntityType;
import com.flowaid.core.dsl.model.type.EnumType;
import com.flowaid.core.dsl.model.type.ListSetType;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import com.flowaid.core.dsl.model.type.Type;

import java.util.HashMap;
import java.util.Map;

public class EntityGenerator {

    private final ModuleContext context;

    public EntityGenerator(ModuleContext context) {
        this.context = context;
    }

    public Map<String, String> generateEntities() {
        Map<String, String> result = new HashMap<>();
        for (EntityFile entity : context.allEntities().values()) {
            result.put(entity.identifier() + ".java", generateEntity(entity));
        }
        return result;
    }

    public String generateEntity(EntityFile entity) {
        StringBuilder sb = new StringBuilder();
        sb.append("package com.example.entity;\n\n");
        sb.append("import java.util.*;\n\n");

        entity.extends_().ifPresent(ref -> {
            if (ref.isResolved()) {
                sb.append("public class ").append(entity.identifier());
                sb.append(" extends ").append(ref.target().identifier()).append(" {\n");
            }
        });

        if (!entity.extends_().isPresent() || !entity.extends_().get().isResolved()) {
            sb.append("public class ").append(entity.identifier()).append(" {\n");
        }

        for (FieldDeclaration field : entity.entityBody()) {
            sb.append("    private ").append(toJavaType(field.type())).append(" ").append(field.identifier()).append(";\n");
        }

        sb.append("}\n");
        return sb.toString();
    }

    public String toJavaType(Type type) {
        if (type == null) {
            return "Object";
        }

        if (type instanceof PrimitiveType primitive) {
            return mapPrimitiveType(primitive.getTypeName());
        }

        if (type instanceof EntityType entityType) {
            if (entityType.isReference() && entityType.reference().isPresent()) {
                return entityType.reference().get().target().identifier();
            }
            if (entityType.identifier().isPresent()) {
                return entityType.identifier().get();
            }
            return "Object";
        }

        if (type instanceof EnumType enumType) {
            if (enumType.isReference() && enumType.reference().isPresent()) {
                return enumType.reference().get().target().identifier();
            }
            return "String";
        }

        if (type instanceof ListSetType listSetType) {
            String elementType = toJavaType(listSetType.elementType());
            if (listSetType.isList()) {
                return "List<" + elementType + ">";
            } else {
                return "Set<" + elementType + ">";
            }
        }

        return "Object";
    }

    private String mapPrimitiveType(String typeName) {
        return switch (typeName) {
            case "String" -> "String";
            case "Long" -> "Long";
            case "Integer" -> "Integer";
            case "Boolean" -> "Boolean";
            case "Double" -> "Double";
            case "Float" -> "Float";
            case "BigDecimal" -> "java.math.BigDecimal";
            case "LocalDate" -> "java.time.LocalDate";
            case "LocalDateTime" -> "java.time.LocalDateTime";
            case "LocalTime" -> "java.time.LocalTime";
            case "Date" -> "java.util.Date";
            case "Object" -> "Object";
            default -> typeName;
        };
    }
}