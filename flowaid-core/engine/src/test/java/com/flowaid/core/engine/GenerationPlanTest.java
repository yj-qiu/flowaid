package com.flowaid.core.engine;

import org.junit.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.Assert.*;

public class GenerationPlanTest {

    @Test
    public void testFileTaskCreation() {
        GenerationPlan.FileTask task = new GenerationPlan.FileTask(
                "order:Order",
                "Order.java",
                "order",
                FileType.ENTITY
        );

        assertEquals("order:Order", task.fileId());
        assertEquals("Order.java", task.fileName());
        assertEquals("order", task.moduleName());
        assertEquals(FileType.ENTITY, task.type());
    }

    @Test
    public void testFileTaskEquality() {
        GenerationPlan.FileTask task1 = new GenerationPlan.FileTask(
                "order:Order", "Order.java", "order", FileType.ENTITY
        );
        GenerationPlan.FileTask task2 = new GenerationPlan.FileTask(
                "order:Order", "Order.java", "order", FileType.ENTITY
        );
        GenerationPlan.FileTask task3 = new GenerationPlan.FileTask(
                "order:OrderService", "OrderService.java", "order", FileType.SERVICE
        );

        assertEquals(task1, task2);
        assertNotEquals(task1, task3);
    }

    @Test
    public void testGenerationPlanCreation() {
        List<GenerationPlan.FileTask> tasks = List.of(
                new GenerationPlan.FileTask("order:Order", "Order.java", "order", FileType.ENTITY),
                new GenerationPlan.FileTask("order:OrderService", "OrderService.java", "order", FileType.SERVICE),
                new GenerationPlan.FileTask("order:OrderController", "OrderController.java", "order", FileType.CONTROLLER)
        );

        GenerationPlan plan = new GenerationPlan(tasks);

        assertEquals(3, plan.tasks().size());
    }

    @Test
    public void testFindByFileId() {
        List<GenerationPlan.FileTask> tasks = List.of(
                new GenerationPlan.FileTask("order:Order", "Order.java", "order", FileType.ENTITY),
                new GenerationPlan.FileTask("order:OrderService", "OrderService.java", "order", FileType.SERVICE)
        );

        GenerationPlan plan = new GenerationPlan(tasks);

        Optional<GenerationPlan.FileTask> found = plan.findByFileId("order:Order");
        assertTrue(found.isPresent());
        assertEquals("Order.java", found.get().fileName());

        Optional<GenerationPlan.FileTask> notFound = plan.findByFileId("order:NonExistent");
        assertFalse(notFound.isPresent());
    }

    @Test
    public void testGroupByType() {
        List<GenerationPlan.FileTask> tasks = List.of(
                new GenerationPlan.FileTask("order:Order", "Order.java", "order", FileType.ENTITY),
                new GenerationPlan.FileTask("order:OrderService", "OrderService.java", "order", FileType.SERVICE),
                new GenerationPlan.FileTask("product:Product", "Product.java", "product", FileType.ENTITY),
                new GenerationPlan.FileTask("order:OrderController", "OrderController.java", "order", FileType.CONTROLLER)
        );

        GenerationPlan plan = new GenerationPlan(tasks);
        Map<FileType, List<GenerationPlan.FileTask>> grouped = plan.groupByType();

        assertEquals(3, grouped.size());
        assertEquals(2, grouped.get(FileType.ENTITY).size());
        assertEquals(1, grouped.get(FileType.SERVICE).size());
        assertEquals(1, grouped.get(FileType.CONTROLLER).size());
    }

    @Test
    public void testGroupByModule() {
        List<GenerationPlan.FileTask> tasks = List.of(
                new GenerationPlan.FileTask("order:Order", "Order.java", "order", FileType.ENTITY),
                new GenerationPlan.FileTask("order:OrderService", "OrderService.java", "order", FileType.SERVICE),
                new GenerationPlan.FileTask("product:Product", "Product.java", "product", FileType.ENTITY)
        );

        GenerationPlan plan = new GenerationPlan(tasks);
        Map<String, List<GenerationPlan.FileTask>> grouped = plan.groupByModule();

        assertEquals(2, grouped.size());
        assertEquals(2, grouped.get("order").size());
        assertEquals(1, grouped.get("product").size());
    }
}