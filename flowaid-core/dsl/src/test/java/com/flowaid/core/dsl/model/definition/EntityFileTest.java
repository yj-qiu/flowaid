package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.type.PrimitiveType;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class EntityFileTest {

    @Test
    public void testConstructor() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);

        EntityFile entity = new EntityFile("User", null, List.of(), range, fileMeta);

        assertEquals("User", entity.identifier());
        assertTrue(entity.entityBody().isEmpty());
    }

    @Test
    public void testWithFields() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);
        PrimitiveType stringType = new PrimitiveType("String", range, fileMeta);
        FieldDeclaration field = new FieldDeclaration("name", stringType, null, range, fileMeta);

        EntityFile entity = new EntityFile("User", null, List.of(field), range, fileMeta);

        assertEquals(1, entity.entityBody().size());
        assertEquals("name", entity.entityBody().get(0).identifier());
    }

    @Test
    public void testChildren() {
        FileMeta fileMeta = new FileMeta("order", "User.fld", "order/User.fld");
        Range range = Range.of(1, 1);

        EntityFile entity = new EntityFile("User", null, List.of(), range, fileMeta);

        assertTrue(entity.children().isEmpty());
    }
}