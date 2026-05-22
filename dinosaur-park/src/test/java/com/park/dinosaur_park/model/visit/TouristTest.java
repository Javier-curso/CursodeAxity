package com.park.dinosaur_park.model.visit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class TouristTest {
    private Tourist tourist;

    @BeforeEach
    void setUp() {
        tourist = new Tourist("Turista-1", "Juan", "ID-1", 1000.0, 10);
    }

    @Test
    public void constructorSuccess() {
        assertEquals("Turista-1", tourist.getId());
        assertEquals(1000.00, tourist.getPresupuestoActual());
        assertEquals(0.0, tourist.getTotalGastado());
        assertEquals(100, tourist.getSatisfaccion());
        assertNull(tourist.getPasaSalida());
    }

    @Test
    public void buySuccess() {
        tourist.comprarItem(200.0);
        assertEquals(800.0, tourist.getPresupuestoActual(), 0.001);
        assertEquals(200.0, tourist.getTotalGastado(), 0.001);
    }

    @Test
    public void reductSatisfactionTest() {
        tourist.reducirSatisfaccion(30);
        assertEquals(70, tourist.getSatisfaccion());

        tourist.reducirSatisfaccion(80);
        assertEquals(0, tourist.getSatisfaccion(), "La satisfacción no debe ser negativa");
    }

    @Test
    public void increaseSatisfactionTest() {
        tourist.setSatisfaccion(50);
        tourist.aumentarSatisfaccion(30);
        assertEquals(80, tourist.getSatisfaccion());

        tourist.aumentarSatisfaccion(50);
        assertEquals(100, tourist.getSatisfaccion());
    }

    @Test
    public void pasarSalida() {
        tourist.pasarSalida(20);
        assertEquals(20, tourist.getPasaSalida());
    }

}