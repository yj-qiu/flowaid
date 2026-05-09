package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.engine.GenerationConfig;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.dsl.model.type.*;
import org.junit.Test;

import static org.junit.Assert.*;

public class TypeAdapterTest {

    private final AdapterRegistry registry = new AdapterRegistry(new GenerationConfig("com.example"));

    @Test
    public void testAdaptPrimitiveType() {
        PrimitiveType type = TestDslFactory.primitiveType("String");

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("String", result.typeName());
        assertNull(result.importPath());
    }

    @Test
    public void testAdaptVoidType() {
        VoidType type = TestDslFactory.voidType();

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("void", result.typeName());
        assertNull(result.importPath());
    }

    @Test
    public void testAdaptWildcardType() {
        WildcardType type = new WildcardType(null, null, com.flowaid.core.dsl.model.core.Range.of(1, 0), java.nio.file.Path.of("test.fld"));

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("?", result.typeName());
        assertNull(result.importPath());
    }

    @Test
    public void testAdaptWildcardTypeWithExtends() {
        Type boundType = TestDslFactory.primitiveType("Number");
        WildcardType type = new WildcardType("extends", boundType, com.flowaid.core.dsl.model.core.Range.of(1, 0), java.nio.file.Path.of("test.fld"));

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("? extends Number", result.typeName());
        assertNull(result.importPath());
    }

    @Test
    public void testAdaptListSetType() {
        PrimitiveType elementType = TestDslFactory.primitiveType("String");
        ListSetType type = TestDslFactory.listType(elementType);

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("List<String>", result.typeName());
        assertNull(result.importPath());
    }

    @Test
    public void testAdaptMapType() {
        PrimitiveType keyType = TestDslFactory.primitiveType("String");
        EntityType valueType = TestDslFactory.entityType("User");
        MapType type = TestDslFactory.mapType(keyType, valueType);

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("Map<String, User>", result.typeName());
        assertNull(result.importPath());
    }

    @Test
    public void testAdaptEnumType() {
        EnumType type = TestDslFactory.enumType("OrderStatus");

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("OrderStatus", result.typeName());
        assertEquals("com.example.order.model.enums.OrderStatus", result.importPath());
    }

    @Test
    public void testAdaptEntityType() {
        EntityType type = TestDslFactory.entityType("User");

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("User", result.typeName());
        assertEquals("com.example.order.model.User", result.importPath());
    }

    @Test
    public void testAdaptEntityTypeRequest() {
        EntityType type = TestDslFactory.entityType("CreateOrderRequest");

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("CreateOrderRequest", result.typeName());
        assertEquals("com.example.order.model.request.CreateOrderRequest", result.importPath());
    }

    @Test
    public void testAdaptEntityTypeResponse() {
        EntityType type = TestDslFactory.entityType("OrderResponse");

        TypeAdapter adapter = new TypeAdapter(registry);
        TypeData result = adapter.adapt("order", type);

        assertEquals("OrderResponse", result.typeName());
        assertEquals("com.example.order.model.response.OrderResponse", result.importPath());
    }

}