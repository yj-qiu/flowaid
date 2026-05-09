package com.flowaid.core.engine.util;

import com.flowaid.core.engine.template.component.*;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class DependencyCollectorTest {

    @Test
    public void testCollectSingle() {
        TypeData typeData = new TypeData("OrderService", "com.example.service.OrderService");
        DependencyData dep = new DependencyData(typeData, "orderService");

        List<DependencyData> deps = DependencyCollector.stream()
                .collect(dep)
                .toList();

        assertEquals(1, deps.size());
        assertEquals("orderService", deps.get(0).variableName());
    }

    @Test
    public void testCollectMultiple() {
        TypeData typeData1 = new TypeData("OrderService", "com.example.service.OrderService");
        TypeData typeData2 = new TypeData("UserService", "com.example.service.UserService");
        DependencyData dep1 = new DependencyData(typeData1, "orderService");
        DependencyData dep2 = new DependencyData(typeData2, "userService");

        List<DependencyData> deps = DependencyCollector.stream()
                .collect(dep1, dep2)
                .toList();

        assertEquals(2, deps.size());
    }

    @Test
    public void testCollectDeduplicates() {
        TypeData typeData = new TypeData("OrderService", "com.example.service.OrderService");
        DependencyData dep1 = new DependencyData(typeData, "orderService");
        DependencyData dep2 = new DependencyData(typeData, "orderService");

        List<DependencyData> deps = DependencyCollector.stream()
                .collect(dep1, dep2)
                .toList();

        assertEquals(1, deps.size());
    }

    @Test
    public void testCollectIgnoresNull() {
        TypeData typeData = new TypeData("OrderService", "com.example.service.OrderService");
        DependencyData dep = new DependencyData(typeData, "orderService");

        List<DependencyData> deps = DependencyCollector.stream()
                .collect(dep, null)
                .toList();

        assertEquals(1, deps.size());
    }

    @Test
    public void testCollectMethods() {
        TypeData serviceType = new TypeData("OrderService", "com.example.service.OrderService");
        TypeData voidType = new TypeData("void", null);

        DependencyData dep = new DependencyData(serviceType, "orderService");
        MethodData method = new MethodData(
                "create",
                null,
                voidType,
                List.of(),
                null,
                List.of(dep)
        );

        List<DependencyData> deps = DependencyCollector.stream()
                .collectMethods(List.of(method))
                .toList();

        assertEquals(1, deps.size());
        assertEquals("orderService", deps.get(0).variableName());
    }

    @Test
    public void testCollectMethodsWithNull() {
        List<DependencyData> deps = DependencyCollector.stream()
                .collectMethods((List<MethodData>) null)
                .toList();

        assertTrue(deps.isEmpty());
    }

    @Test
    public void testCollectMethodsWithNullElements() {
        TypeData serviceType = new TypeData("OrderService", "com.example.service.OrderService");
        TypeData voidType = new TypeData("void", null);

        DependencyData dep = new DependencyData(serviceType, "orderService");
        MethodData method = new MethodData(
                "create",
                null,
                voidType,
                List.of(),
                null,
                List.of(dep)
        );

        List<DependencyData> deps = DependencyCollector.stream()
                .collectMethods(Arrays.asList(method, null))
                .toList();

        assertEquals(1, deps.size());
    }

    @Test
    public void testCollectEndpoints() {
        TypeData serviceType = new TypeData("OrderService", "com.example.service.OrderService");
        DependencyData dep = new DependencyData(serviceType, "orderService");

        DelegatesData delegates = new DelegatesData("orderService", "getOrder", dep);
        EndpointData endpoint = new EndpointData(
                "getOrder",
                "GET",
                "/orders/{id}",
                null,
                List.of(),
                null,
                delegates
        );

        List<DependencyData> deps = DependencyCollector.stream()
                .collectEndpoints(List.of(endpoint))
                .toList();

        assertEquals(1, deps.size());
        assertEquals("orderService", deps.get(0).variableName());
    }

    @Test
    public void testCollectEndpointsWithNull() {
        List<DependencyData> deps = DependencyCollector.stream()
                .collectEndpoints((List<EndpointData>) null)
                .toList();

        assertTrue(deps.isEmpty());
    }

    @Test
    public void testCollectDelegates() {
        TypeData serviceType = new TypeData("OrderService", "com.example.service.OrderService");
        DependencyData dep = new DependencyData(serviceType, "orderService");

        DelegatesData delegates = new DelegatesData("orderService", "getOrder", dep);

        List<DependencyData> deps = DependencyCollector.stream()
                .collectDelegates(delegates)
                .toList();

        assertEquals(1, deps.size());
        assertEquals("orderService", deps.get(0).variableName());
    }

    @Test
    public void testCollectDelegatesWithNull() {
        List<DependencyData> deps = DependencyCollector.stream()
                .collectDelegates(null)
                .toList();

        assertTrue(deps.isEmpty());
    }

    @Test
    public void testToListReturnsCopy() {
        TypeData typeData = new TypeData("OrderService", "com.example.service.OrderService");
        DependencyData dep = new DependencyData(typeData, "orderService");

        DependencyCollector collector = DependencyCollector.stream()
                .collect(dep);

        List<DependencyData> list1 = collector.toList();
        List<DependencyData> list2 = collector.toList();

        assertNotSame(list1, list2);
        assertEquals(list1, list2);
    }

    @Test
    public void testFluentInterface() {
        TypeData serviceType1 = new TypeData("OrderService", "com.example.service.OrderService");
        TypeData serviceType2 = new TypeData("UserService", "com.example.service.UserService");
        DependencyData dep1 = new DependencyData(serviceType1, "orderService");
        DependencyData dep2 = new DependencyData(serviceType2, "userService");

        List<DependencyData> deps = DependencyCollector.stream()
                .collect(dep1)
                .collect(dep2)
                .toList();

        assertEquals(2, deps.size());
    }
}