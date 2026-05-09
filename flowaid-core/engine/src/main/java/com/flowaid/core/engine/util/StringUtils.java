package com.flowaid.core.engine.util;

import com.flowaid.core.engine.FileType;

public class StringUtils {

    private static final String REQUEST_SUFFIX = "Request";
    private static final String RESPONSE_SUFFIX = "Response";
    private static final String SERVICE_SUFFIX = "Service";
    private static final String COMPONENT_SUFFIX = "Component";
    private static final String UTIL_SUFFIX = "Util";

    public static FileType resolveFileType(String name) {
        if (name == null) {
            return null;
        }
        if (name.endsWith(REQUEST_SUFFIX)) {
            return FileType.REQUEST;
        }
        if (name.endsWith(RESPONSE_SUFFIX)) {
            return FileType.RESPONSE;
        }
        if (name.endsWith(SERVICE_SUFFIX)) {
            return FileType.SERVICE;
        }
        if (name.endsWith(COMPONENT_SUFFIX)) {
            return FileType.CONTROLLER;
        }
        if (name.endsWith(UTIL_SUFFIX)) {
            return FileType.UTIL;
        }
        return null;
    }

    /**
     * 驼峰转蛇形命名。
     * <p>
     * 例如：orderId → order_id, myOrderID → my_order_i_d
     *
     * @param name 驼峰命名字符串
     * @return 蛇形命名字符串
     */
    public static String toSnakeCase(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }
        return name.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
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
