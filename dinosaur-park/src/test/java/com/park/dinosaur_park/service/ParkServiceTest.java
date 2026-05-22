package com.park.dinosaur_park.service;

import com.park.dinosaur_park.event.Event;
import com.park.dinosaur_park.event.EventType;
import com.park.dinosaur_park.model.visit.Tourist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ParkServiceTest {

    private ParkService parkService;
    private Tourist tourist;
    private Tourist tourist2;

    @BeforeEach
    void setUp() {
        parkService = new ParkService();
        tourist = new Tourist("Tourist-1", "Juan", "ID-1", 100.0, 1);
        tourist.setSatisfaccion(50);
        tourist2 = new Tourist("Tourist-2", "Juana", "ID-2", 100.0, 1);
        tourist2.setSatisfaccion(50);
    }

    @Test
    public void impactSatisfactionTest() {
        Event event = new Event(EventType.DINOSAUR_ESCAPE, "Se escapó un T-REX");
        List<Tourist> tourists = Arrays.asList(tourist, tourist);
        assertEquals(50, tourist.getSatisfaccion());
        assertEquals(50, tourist2.getSatisfaccion());
    }

    @Test
    public void eventNullTest() {
        assertDoesNotThrow(() -> {
            parkService.cargarEvento(null, null);
            parkService.cargarEvento(new Event(EventType.STORM_CLIMATE, "Test"), null);
        });
    }

}