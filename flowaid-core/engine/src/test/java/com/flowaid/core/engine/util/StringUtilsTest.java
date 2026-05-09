package com.flowaid.core.engine.util;

import com.flowaid.core.engine.FileType;
import org.junit.Test;

import static org.junit.Assert.*;

public class StringUtilsTest {

    @Test
    public void testToSnakeCase() {
        assertEquals("order_id", StringUtils.toSnakeCase("orderId"));
        assertEquals("my_order_id", StringUtils.toSnakeCase("myOrderID"));
        assertEquals("user", StringUtils.toSnakeCase("user"));
        assertEquals("order", StringUtils.toSnakeCase("Order"));
        assertEquals("xml_content", StringUtils.toSnakeCase("XMLContent"));
    }

    @Test
    public void testToSnakeCaseComplexCases() {
        assertEquals("my_xml_content", StringUtils.toSnakeCase("myXMLContent"));
        assertEquals("order_id", StringUtils.toSnakeCase("OrderId"));
        assertEquals("order_detail_id", StringUtils.toSnakeCase("orderDetailId"));
        assertEquals("order_detail", StringUtils.toSnakeCase("OrderDetail"));
        assertEquals("http_request", StringUtils.toSnakeCase("HTTPRequest"));
        assertEquals("url_path", StringUtils.toSnakeCase("URLPath"));
        assertEquals("api_id", StringUtils.toSnakeCase("ApiID"));
        assertEquals("id", StringUtils.toSnakeCase("ID"));
        assertEquals("get_html_content", StringUtils.toSnakeCase("getHTMLContent"));
        assertEquals("parse_html_document", StringUtils.toSnakeCase("parseHTMLDocument"));
    }

    @Test
    public void testToSnakeCaseWithNull() {
        assertNull(StringUtils.toSnakeCase(null));
    }

    @Test
    public void testToSnakeCaseWithEmpty() {
        assertEquals("", StringUtils.toSnakeCase(""));
    }

    @Test
    public void testToCamelCase() {
        assertEquals("orderService", StringUtils.toCamelCase("OrderService"));
        assertEquals("orderService", StringUtils.toCamelCase("orderService"));
        assertEquals("user", StringUtils.toCamelCase("User"));
        assertEquals("u", StringUtils.toCamelCase("U"));
    }

    @Test
    public void testToCamelCaseWithNull() {
        assertNull(StringUtils.toCamelCase(null));
    }

    @Test
    public void testToCamelCaseWithEmpty() {
        assertEquals("", StringUtils.toCamelCase(""));
    }

    @Test
    public void testToTitleCase() {
        assertEquals("Get", StringUtils.toTitleCase("GET"));
        assertEquals("Orderservice", StringUtils.toTitleCase("OrderService"));
        assertEquals("Orderservice", StringUtils.toTitleCase("orderService"));
        assertEquals("U", StringUtils.toTitleCase("u"));
        assertEquals("", StringUtils.toTitleCase(""));
    }

    @Test
    public void testToTitleCaseWithNull() {
        assertNull(StringUtils.toTitleCase(null));
    }

    @Test
    public void testToTitleCaseWithEmpty() {
        assertEquals("", StringUtils.toTitleCase(""));
    }

    @Test
    public void testToPascalCase() {
        assertEquals("OrderService", StringUtils.toPascalCase("orderService"));
        assertEquals("OrderService", StringUtils.toPascalCase("OrderService"));
        assertEquals("U", StringUtils.toPascalCase("u"));
        assertEquals("", StringUtils.toPascalCase(""));
    }

    @Test
    public void testToPascalCaseWithNull() {
        assertNull(StringUtils.toPascalCase(null));
    }

    @Test
    public void testToPascalCaseWithEmpty() {
        assertEquals("", StringUtils.toPascalCase(""));
    }

    @Test
    public void testRemoveSuffix() {
        assertEquals("Order", StringUtils.removeSuffix("OrderService", "Service"));
        assertEquals("OrderService", StringUtils.removeSuffix("OrderService", "Mapper"));
        assertEquals("OrderService", StringUtils.removeSuffix("OrderService", ""));
        assertNull(StringUtils.removeSuffix(null, "Service"));
        assertEquals("OrderService", StringUtils.removeSuffix("OrderService", null));
    }
}