package com.park.dinosaur_park.model.worker;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorkerTest {
    @Test
    public void constructorSuccessTest() {
        Worker worker = new Worker("W-1", "Juan", "Técnico");

        assertEquals("W-1", worker.getId());
        assertEquals("Juan", worker.getName());
        assertEquals("Técnico", worker.getRole());
        assertTrue(worker.isAvaible());
    }

    @Test
    public void setAvaibleTest() {
        Worker worker = new Worker("W-1", "Juan", "Técnico");
        worker.setAvaible(false);
        assertFalse(worker.isAvaible());

        worker.setAvaible(true);
        assertTrue(worker.isAvaible());
    }
}