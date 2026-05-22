package com.park.dinosaur_park.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class EventTest {

    private Event event;

    @BeforeEach
    void setUp() {
        event = new Event(EventType.FAILURE_VEHICLE, "Fallo de prueba");
    }

    @Test
    public void descriptionSuccessTest() {
        assertEquals("Fallo de prueba", event.getDescription());
    }

    @Test
    public void typeSucessTest() {
        assertEquals(EventType.FAILURE_VEHICLE, event.getType());
    }

    @Test
    public void timesEventIsNotNullTest() {
        assertNotNull(event.getTimesevent(), "El timesevent no debería ser nullo");
    }

    @Test
    public void relatedEntitySucess() {
        event.setRelatedEntityId("Vehículo-001");
        assertEquals("Vehículo-001", event.getRelatedEntityId());
    }


}