package com.flowaid.core.dsl.validating;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ValidatingDispatcherTest {

    private ValidatingDispatcher dispatcher;
    private boolean handlerCalled;

    @Before
    public void setUp() {
        dispatcher = new ValidatingDispatcher();
        handlerCalled = false;
    }

    @Test
    public void testRegister() {
        dispatcher.register(ValidatingEvent.EntityVisited.class, new TestValidator());

        assertEquals(1, dispatcher.registeredEventTypes().size());
        assertTrue(dispatcher.registeredEventTypes().contains(ValidatingEvent.EntityVisited.class));
    }

    @Test
    public void testRegisterMultipleValidators() {
        dispatcher.register(ValidatingEvent.EntityVisited.class, new TestValidator());
        dispatcher.register(ValidatingEvent.EntityVisited.class, new TestValidator());

        assertEquals(1, dispatcher.registeredEventTypes().size());
    }

    @Test
    public void testDispatch_NoHandler() {
        ValidatingContext context = new ValidatingContext(new com.flowaid.core.dsl.model.context.ModuleContext());
        ValidatingEvent event = new ValidatingEvent.EntityVisited(null, context);

        dispatcher.dispatch(event);
        assertFalse(handlerCalled);
    }

    @Test
    public void testDispatch_WithHandler() {
        dispatcher.register(ValidatingEvent.EntityVisited.class, new TestValidator());

        ValidatingContext context = new ValidatingContext(new com.flowaid.core.dsl.model.context.ModuleContext());
        ValidatingEvent event = new ValidatingEvent.EntityVisited(null, context);

        dispatcher.dispatch(event);
    }

    @Test
    public void testRegisteredEventTypes() {
        dispatcher.register(ValidatingEvent.EntityVisited.class, new TestValidator());
        dispatcher.register(ValidatingEvent.ServiceVisited.class, new TestValidator());

        assertEquals(2, dispatcher.registeredEventTypes().size());
    }

    @Test
    public void testRegister_SingleValidator() {
        dispatcher.register(new TestValidator());
    }

    private class TestValidator implements Validator {
        @Override
        public String name() {
            return "TestValidator";
        }

        @Override
        public void onEvent(ValidatingEvent event, ValidatingContext context) {
            handlerCalled = true;
        }
    }
}