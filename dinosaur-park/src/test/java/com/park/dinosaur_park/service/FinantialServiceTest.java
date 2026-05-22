package com.park.dinosaur_park.service;

import com.park.dinosaur_park.model.visit.Tourist;
import com.park.dinosaur_park.repository.FinantialRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FinantialServiceTest {
    @Mock
    private FinantialRepository finantialRepository;

    @Mock
    private Tourist tourist;

    private FinantialService finantialService;

    @BeforeEach
    void setUp() {
        finantialService = new FinantialService(finantialRepository);
    }

    @Test
    public void ventaSuccessTest() {
        when(tourist.getPresupuestoActual()).thenReturn(100.0);
        double precio = 50.0;

        finantialService.ventaBoleto(tourist, precio);

        assertEquals(50.0, finantialService.getTotalIngresos());
        verify(tourist).comprarItem(precio);
        verify(finantialRepository).saveTransaction("INGRESO", "BOLETO", precio);
    }

    @Test
    public void ventaFailureTest() {
        when(tourist.getPresupuestoActual()).thenReturn(20.0);
        double precio = 50.0;

        finantialService.ventaBoleto(tourist, precio);

        assertEquals(0.0, finantialService.getTotalIngresos());
        verify(tourist, never()).comprarItem(anyDouble());
        verify(finantialRepository, never()).saveTransaction(anyString(), anyString(), anyDouble());
    }

    @Test
    public void compraDeTuristaSuccessTest() {
        when(tourist.getPresupuestoActual()).thenReturn(100.0);
        String categoria = "COMIDA";
        double monto = 30.0;

        finantialService.regConsumo(tourist, categoria, monto);

        assertEquals(30.0, finantialService.getTotalIngresos());
        verify(finantialRepository).saveTransaction("INGRESO", "COMIDA", monto);
    }

    @Test
    public void gastoParqueTest() {
        finantialService.regGasto("REPARACIÓN", 200.0);

        assertEquals(200.0, finantialService.getTotalGastos());
        assertEquals(-200.0, finantialService.balanceIngresos());
        verify(finantialRepository).saveTransaction("GASTO", "REPARACIÓN", 200.0);
    }

    @Test
    public void calculoBalanceSuccessTest() {
        when(tourist.getPresupuestoActual()).thenReturn(1000.0);
        finantialService.ventaBoleto(tourist, 100.0);
        finantialService.regGasto("DINOSAURIO", 40.0);

        assertEquals(60.0, finantialService.balanceIngresos());
    }
}

