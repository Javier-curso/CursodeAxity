package com.park.dinosaur_park.view;

import com.park.dinosaur_park.model.visit.Tourist;
import com.park.dinosaur_park.service.FinantialService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ConsoleViewTest {
    private ConsoleView consoleView;

    @Mock
    private FinantialService finantialService;

    @Mock
    private Tourist tourist1;

    @Mock
    private Tourist tourist2;

    @BeforeEach
    void setUp() {
        consoleView = new ConsoleView();
    }

    @Test
    public void startSimulationSuccessTest() {
        consoleView.mostrarStartSimulation();
    }

    @Test
    public void stepSimulationSuccessTest() {
        consoleView.mostrarPasoSimulation(1, 100);
    }

    @Test
    public void statusTouristSuccessTest() {
        when(tourist1.getPasaSalida()).thenReturn(null);
        when(tourist2.getPasaSalida()).thenReturn(10);
        List<Tourist> tourists = Arrays.asList(tourist1, tourist2);

        consoleView.mostrarEstadoTourist(tourists);
    }

    @Test
    public void finantialReportSuccessTest() {
        when(finantialService.getTotalIngresos()).thenReturn(1000.0);
        when(finantialService.getTotalGastos()).thenReturn(500.0);

        consoleView.mostrarReporteFinanciero(finantialService);

        verify(finantialService).getTotalIngresos();
        verify(finantialService).getTotalGastos();
    }
}
