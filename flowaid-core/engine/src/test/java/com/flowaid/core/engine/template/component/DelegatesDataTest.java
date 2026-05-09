package com.flowaid.core.engine.template.component;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class DelegatesDataTest {

    @Test
    public void testToInvokeExpression() {
        DependencyData dep = new DependencyData(
                new TypeData("OrderService", "com.example.service.OrderService"),
                "orderService"
        );
        DelegatesData delegates = new DelegatesData("OrderService", "getOrder", dep);

        assertEquals("OrderService.getOrder()", delegates.toInvokeExpression());
    }

    @Test
    public void testToInvokeExpressionWithParameters() {
        DependencyData dep = new DependencyData(
                new TypeData("OrderService", "com.example.service.OrderService"),
                "orderService"
        );
        DelegatesData delegates = new DelegatesData("OrderService", "getOrder", dep);

        ParameterData param1 = new ParameterData("id", new TypeData("String", "java.lang.String"), null);
        ParameterData param2 = new ParameterData("includeDetails", new TypeData("Boolean", "java.lang.Boolean"), null);

        String result = delegates.toInvokeExpression(List.of(param1, param2));

        assertEquals("OrderService.getOrder(id, includeDetails)", result);
    }

    @Test
    public void testToInvokeExpressionWithEmptyParameters() {
        DependencyData dep = new DependencyData(
                new TypeData("OrderService", "com.example.service.OrderService"),
                "orderService"
        );
        DelegatesData delegates = new DelegatesData("OrderService", "getOrder", dep);

        String result = delegates.toInvokeExpression(List.of());

        assertEquals("OrderService.getOrder()", result);
    }

    @Test
    public void testToInvokeExpressionWithNullParameters() {
        DependencyData dep = new DependencyData(
                new TypeData("OrderService", "com.example.service.OrderService"),
                "orderService"
        );
        DelegatesData delegates = new DelegatesData("OrderService", "getOrder", dep);

        String result = delegates.toInvokeExpression(null);

        assertEquals("OrderService.getOrder()", result);
    }

    @Test
    public void testGetters() {
        DependencyData dep = new DependencyData(
                new TypeData("OrderService", "com.example.service.OrderService"),
                "orderService"
        );
        DelegatesData delegates = new DelegatesData("OrderService", "getOrder", dep);

        assertEquals("OrderService", delegates.serviceName());
        assertEquals("getOrder", delegates.methodName());
        assertSame(dep, delegates.dependency());
    }
}