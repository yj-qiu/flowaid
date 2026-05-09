package com.flowaid.core.engine.util;

import com.flowaid.core.engine.FileType;

public class StringUtils {

    /**
     * 驼峰转蛇形命名。
     * <p>
     * 例如：orderId → order_id, myOrderID → my_order_id
     *
     * @param name 驼峰命名字符串
     * @return 蛇形命名字符串
     */
    public static String toSnakeCase(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }
        return name
                .replaceAll("([A-Z]+)([A-Z][a-z])", "$1_$2")
                .replaceAll("([a-z])([A-Z])", "$1_$2")
                .toLowerCase();
    }

    /**
     * 首字母小写（其余字母不变）。
     * <p>
     * 例如：OrderService → orderService, orderService → orderService
     *
     * @param str 输入字符串
     * @return 首字母小写的字符串
     */
    public static String toCamelCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }

    /**
     * 首字母大写，其余字母小写。
     * <p>
     * 例如：GET → Get, OrderService → OrderService, orderService → OrderService
     *
     * @param str 输入字符串
     * @return 首字母大写、其余小写的字符串
     */
    public static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    /**
     * 首字母大写（其余字母不变）。
     * <p>
     * 例如：orderService → OrderService, OrderService → OrderService
     *
     * @param str 输入字符串
     * @return 首字母大写的字符串
     */
    public static String toPascalCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /**
     * 去除指定后缀。
     * <p>
     * 例如：OrderService, "Service" → Order
     *
     * @param str   输入字符串
     * @param suffix 要去除的后缀
     * @return 去除后缀后的字符串
     */
    public static String removeSuffix(String str, String suffix) {
        if (str == null || suffix == null) {
            return str;
        }
        if (str.endsWith(suffix)) {
            return str.substring(0, str.length() - suffix.length());
        }
        return str;
    }
}
