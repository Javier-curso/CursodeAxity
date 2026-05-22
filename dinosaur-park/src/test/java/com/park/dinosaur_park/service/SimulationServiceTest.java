package com.park.dinosaur_park.service;

import com.park.dinosaur_park.config.AppConfig;
import com.park.dinosaur_park.event.EventHandler;
import com.park.dinosaur_park.patterns.DinosaurFactory;
import com.park.dinosaur_park.repository.EventRepository;
import com.park.dinosaur_park.repository.TouristRepository;
import com.park.dinosaur_park.view.ConsoleView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.internal.verification.VerificationModeFactory.atLeastOnce;

@ExtendWith(MockitoExtension.class)
class SimulationServiceTest {

    @Mock
    private ConsoleView consoleView;
    @Mock
    private EventRepository eventRepository;
    @Mock
    private DinosaurFactory dinosaurFactory;
    @Mock
    private ParkService parkService;
    @Mock
    private EventHandler eventHandler;
    @Mock
    private FinantialService finantialService;
    @Mock
    private ZoneService zoneService;
    @Mock
    private AppConfig appConfig;
    @Mock
    private TouristRepository touristRepository;

    private SimulationService simulationService;

    @BeforeEach
    void setUp() {
        simulationService = new SimulationService(
                eventHandler, finantialService, zoneService, parkService,
                dinosaurFactory, appConfig, touristRepository, eventRepository, consoleView
        );
    }

    @Test
    public void startSimulatorSuccessTest() {
        when(appConfig.getIntProperty("park.starts.energy")).thenReturn(100);
        when(appConfig.getIntProperty("tourists.count")).thenReturn(0);
        when(dinosaurFactory.createDinosaur()).thenReturn(Collections.emptyList());

        simulationService.startSimulator();

        verify(consoleView).mostrarStartSimulation();
        verify(dinosaurFactory).createDinosaur();
    }

    @Test
    public void simulatorGastosTest() {
        when(appConfig.getIntProperty("park.starts.energy")).thenReturn(100);
        when(appConfig.getIntProperty("tourists.count")).thenReturn(0);

        simulationService.startSimulator();

        verify(finantialService, atLeastOnce()).regGasto(eq("ENERGÍA"), anyDouble());
        verify(finantialService, atLeastOnce()).regGasto(eq("MANTENIMIENTO"), anyDouble());
    }

    @Test
    public void eventSatisfactionVehicleTest() {
        when(appConfig.getDoubleProperty("probability.vehicle_failure")).thenReturn(1.0);
        when(appConfig.getDoubleProperty("probability.escape_dinosaur")).thenReturn(0.0);
        when(appConfig.getDoubleProperty("probability.light_out")).thenReturn(0.0);
        when(appConfig.getDoubleProperty("probability.storm")).thenReturn(0.0);

        simulationService.startSimulator();

        verify(eventHandler, atLeastOnce()).triggerEvent(any());
    }
}
