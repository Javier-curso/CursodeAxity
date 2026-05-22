package com.park.dinosaur_park.view;

import com.park.dinosaur_park.model.visit.Tourist;
import com.park.dinosaur_park.service.FinantialService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConsoleView {
    public void mostrarStartSimulation() {
        System.out.println("-----------------------------------------------");
        System.out.println("                __");
        System.out.println("               / *_) . -♥-SIMULADOR-♥-");
        System.out.println("     _,—-,_/  /             PARQUE      ");
        System.out.println("    /            /");
        System.out.println("_/…(…|.(…|)");
        System.out.println("/__.-|_|–|_|");
        System.out.println("-----------------------------------------------");
        System.out.println("          BIEVENIDO AL SIMULADOR               ");
        System.out.println("El simulador esta inicializando... espere......");
    }

    public void mostrarPasoSimulation(int step, int energia) {
        System.out.println("------------------------------------------");
        System.out.println(" Simulación número" + step + " | Energía Disponible" + energia);
        System.out.println("-------------------------------------------");
    }

    public void mostrarEstadoTourist(List<Tourist> activeTourist) {
        long inPark = activeTourist.stream().filter(t -> t.getPasaSalida() == null).count();
        long inEvacuate = activeTourist.stream().filter(t -> t.getPasaSalida() != null).count();
        System.out.println("[Información de Tutistas]: Visitantes en el parque: " + inPark + " y han sido evacuados: " + inEvacuate);
    }

    public void mostrarReporteFinanciero(FinantialService finantialService) {
        System.out.println("--------------------------------------------------------");
        System.out.println("-------------------SIMULACIÓN EXITOSA-------------------");
        System.out.println("--------------------------------------------------------");
        System.out.println(String.format("Ingreso total: $%.2f", finantialService.getTotalIngresos()));
        System.out.println(String.format("Gastos totales en el parque: $%.2f", finantialService.getTotalGastos()));
    }

}
