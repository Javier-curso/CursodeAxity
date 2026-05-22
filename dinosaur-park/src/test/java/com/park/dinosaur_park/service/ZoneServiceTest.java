package com.park.dinosaur_park.service;

import com.park.dinosaur_park.model.visit.Tourist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.internal.verification.VerificationModeFactory.times;

@ExtendWith(MockitoExtension.class)
class ZoneServiceTest {
    @Mock
    private FinantialService finantialService;
    @Mock
    private Tourist tourist;
    private ZoneService zoneService;

    @BeforeEach
    void setUp() {
        lenient().when(tourist.getName()).thenReturn("TestTourist");
        zoneService = new ZoneService(finantialService);
    }

    @Test
    public void visitCentralSuccessTest() {
        when(tourist.getPresupuestoActual()).thenReturn(30.0);
        zoneService.visitaZone(tourist, "CENTRAL");
        verify(finantialService).regConsumo(tourist, "SOUVENIR", 25.0);
        verify(tourist).aumentarSatisfaccion(10);
    }

    @Test
    public void visitBathSuccessTest() {
        when(tourist.getPresupuestoActual()).thenReturn(50.0);
        zoneService.visitaZone(tourist, "BAÑOS");
        verify(finantialService).regConsumo(tourist, "Servicio Premium", 40.0);
        verify(tourist).aumentarSatisfaccion(25);
    }

    @Test
    public void visitObservatoryFailureTest() {
        when(tourist.getPresupuestoActual()).thenReturn(10.0);
        zoneService.visitaZone(tourist, "OBSERVATORIO");
        verify(finantialService, never()).regConsumo(any(), anyString(), anyDouble());
        verify(tourist).reducirSatisfaccion(25);
    }

    @Test
    public void visitZoneFailureTest() {
        for (int i = 0; i < 5; i++) {
            zoneService.visitaZone(tourist, "BAÑOS");
        }
        zoneService.visitaZone(tourist, "BAÑOS");
        verify(tourist).reducirSatisfaccion(15);
        verify(finantialService, never()).regConsumo(any(), anyString(), anyDouble());
    }

    @Test
    public void freeOcupationSuccessTest() {
        when(tourist.getPresupuestoActual()).thenReturn(100.0);
        zoneService.visitaZone(tourist, "CENTRAL");
        verify(finantialService, times(1)).regConsumo(eq(tourist), eq("SOUVENIR"), eq(25.0));
        reset(finantialService);
        zoneService.liberarZone("CENTRAL");
        zoneService.visitaZone(tourist, "CENTRAL");
        verify(finantialService, times(1)).regConsumo(eq(tourist), eq("SOUVENIR"), eq(25.0));
    }
}