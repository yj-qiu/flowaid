package com.flowaid.core.engine.util;

import com.flowaid.core.engine.template.component.*;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class ImportCollectorTest {

    @Test
    public void testCollectStrings() {
        List<String> imports = ImportCollector.stream()
                .collect("java.util.List", "java.util.Map", "java.lang.String")
                .toList();

        assertEquals(3, imports.size());
        assertTrue(imports.contains("java.util.List"));
        assertTrue(imports.contains("java.util.Map"));
        assertTrue(imports.contains("java.lang.String"));
    }

    @Test
    public void testCollectDeduplicates() {
        List<String> imports = ImportCollector.stream()
                .collect("java.util.List", "java.util.List", "java.util.List")
                .toList();

        assertEquals(1, imports.size());
    }

    @Test
    public void testCollectIgnoresNull() {
        List<String> imports = ImportCollector.stream()
                .collect("java.util.List", null, "java.util.Map")
                .toList();

        assertEquals(2, imports.size());
    }

    @Test
    public void testCollectType() {
        TypeData typeData = new TypeData("String", "java.lang.String");

        List<String> imports = ImportCollector.stream()
                .collectType(typeData)
                .toList();

        assertEquals(1, imports.size());
        assertEquals("java.lang.String", imports.get(0));
    }

    @Test
    public void testCollectTypeWithNullImportPath() {
        TypeData typeData = new TypeData("int", null);

        List<String> imports = ImportCollector.stream()
                .collectType(typeData)
                .toList();

        assertTrue(imports.isEmpty());
    }

    @Test
    public void testCollectTypeWithNull() {
        List<String> imports = ImportCollector.stream()
                .collectType((TypeData) null)
                .toList();

        assertTrue(imports.isEmpty());
    }

    @Test
    public void testCollectParameters() {
        TypeData stringType = new TypeData("String", "java.lang.String");
        TypeData longType = new TypeData("Long", "java.lang.Long");

        ParameterData param1 = new ParameterData("name", stringType, null);
        ParameterData param2 = new ParameterData("id", longType, null);

        List<String> imports = ImportCollector.stream()
                .collectParameters(List.of(param1, param2))
                .toList();

        assertEquals(2, imports.size());
        assertTrue(imports.contains("java.lang.String"));
        assertTrue(imports.contains("java.lang.Long"));
    }

    @Test
    public void testCollectParametersWithNull() {
        List<String> imports = ImportCollector.stream()
                .collectParameters((List<ParameterData>) null)
                .toList();

        assertTrue(imports.isEmpty());
    }

    @Test
    public void testCollectParametersWithNullElement() {
        TypeData stringType = new TypeData("String", "java.lang.String");
        ParameterData param1 = new ParameterData("name", stringType, null);

        List<String> imports = ImportCollector.stream()
                .collectParameters(Arrays.asList(param1, null))
                .toList();

        assertEquals(1, imports.size());
    }

    @Test
    public void testCollectMethods() {
        TypeData stringType = new TypeData("String", "java.lang.String");
        TypeData longType = new TypeData("Long", "java.lang.Long");
        TypeData voidType = new TypeData("void", null);

        ParameterData param1 = new ParameterData("name", stringType, null);
        MethodData method = new MethodData(
                "create",
                null,
                longType,
                List.of(param1),
                null,
                List.of()
        );

        List<String> imports = ImportCollector.stream()
                .collectMethods(List.of(method))
                .toList();

        assertEquals(2, imports.size());
        assertTrue(imports.contains("java.lang.String"));
        assertTrue(imports.contains("java.lang.Long"));
    }

    @Test
    public void testCollectMethodsWithNull() {
        List<String> imports = ImportCollector.stream()
                .collectMethods((List<MethodData>) null)
                .toList();

        assertTrue(imports.isEmpty());
    }

    @Test
    public void testCollectEndpoints() {
        TypeData stringType = new TypeData("String", "java.lang.String");
        TypeData userType = new TypeData("User", "com.example.model.User");

        ParameterData param1 = new ParameterData("id", stringType, null);
        EndpointData endpoint = new EndpointData(
                "getUser",
                "GET",
                "/users/{id}",
                userType,
                List.of(param1),
                null,
                null
        );

        List<String> imports = ImportCollector.stream()
                .collectEndpoints(List.of(endpoint))
                .toList();

        assertEquals(2, imports.size());
        assertTrue(imports.contains("java.lang.String"));
        assertTrue(imports.contains("com.example.model.User"));
    }

    @Test
    public void testCollectEndpointsWithNull() {
        List<String> imports = ImportCollector.stream()
                .collectEndpoints((List<EndpointData>) null)
                .toList();

        assertTrue(imports.isEmpty());
    }

    @Test
    public void testCollectDependencies() {
        TypeData serviceType = new TypeData("OrderService", "com.example.service.OrderService");
        DependencyData dep = new DependencyData(serviceType, "orderService");

        List<String> imports = ImportCollector.stream()
                .collectDependencies(List.of(dep))
                .toList();

        assertEquals(1, imports.size());
        assertEquals("com.example.service.OrderService", imports.get(0));
    }

    @Test
    public void testCollectDependenciesWithNull() {
        List<String> imports = ImportCollector.stream()
                .collectDependencies((List<DependencyData>) null)
                .toList();

        assertTrue(imports.isEmpty());
    }

    @Test
    public void testCollectFields() {
        TypeData stringType = new TypeData("String", "java.lang.String");
        TypeData longType = new TypeData("Long", "java.lang.Long");

        FieldData field1 = new FieldData("name", stringType, "name", null, null);
        FieldData field2 = new FieldData("id", longType, "id", null, null);

        List<String> imports = ImportCollector.stream()
                .collectFields(List.of(field1, field2))
                .toList();

        assertEquals(2, imports.size());
        assertTrue(imports.contains("java.lang.String"));
        assertTrue(imports.contains("java.lang.Long"));
    }

    @Test
    public void testCollectFieldsWithNull() {
        List<String> imports = ImportCollector.stream()
                .collectFields((List<FieldData>) null)
                .toList();

        assertTrue(imports.isEmpty());
    }

    @Test
    public void testToListReturnsCopy() {
        ImportCollector collector = ImportCollector.stream()
                .collect("java.util.List");

        List<String> list1 = collector.toList();
        List<String> list2 = collector.toList();

        assertNotSame(list1, list2);
        assertEquals(list1, list2);
    }

    @Test
    public void testFluentInterface() {
        List<String> imports = ImportCollector.stream()
                .collect("java.util.List")
                .collect("java.util.Map")
                .collectType(new TypeData("String", "java.lang.String"))
                .toList();

        assertEquals(3, imports.size());
    }
}