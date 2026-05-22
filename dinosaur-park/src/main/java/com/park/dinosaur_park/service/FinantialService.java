package com.park.dinosaur_park.service;

import com.park.dinosaur_park.model.visit.Tourist;
import com.park.dinosaur_park.repository.FinantialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FinantialService {

    private final FinantialRepository finantialRepository;
    private double totalIngresos = 0.0;
    private double totalGastos = 0.0;

    @Autowired
    public FinantialService(FinantialRepository finantialRepository) {
        this.finantialRepository = finantialRepository;
    }

    public void ventaBoleto(Tourist tourist, double precioBoleto) {
        if (tourist.getPresupuestoActual() >= precioBoleto) {
            tourist.comprarItem(precioBoleto);
            this.totalIngresos += precioBoleto;

            finantialRepository.saveTransaction("INGRESO", "BOLETO", precioBoleto);
            System.out.println("Venta de boleto para " + tourist.getName() + "por $" + precioBoleto);
        } else {
            System.out.println("El visitante: " + tourist.getName() + "no cuenta con fondos suficientes para adquirir el boleto");
        }
    }

    public void regConsumo(Tourist tourist, String category, double monto) {
        if (tourist.getPresupuestoActual() >= monto) {
            tourist.comprarItem(monto);
            this.totalIngresos += monto;

            finantialRepository.saveTransaction("INGRESO", category.toUpperCase(), monto);
            System.out.println("Control de finanzas: " + tourist.getName() + "consumió en el parque" + category + " por " + monto);

        } else {
            System.out.println("Control de finanzas: Transacción rechazada" + tourist.getName() + " por fondos insuficientes para adquirir " + category);
        }
    }

    public void regGasto(String category, double costo) {
        this.totalGastos += costo;

        finantialRepository.saveTransaction("GASTO", category.toUpperCase(), costo);
        System.out.println("Control de finanzas: El gasto operativo registrado por " + category + "por el costo de " + costo);

    }

    public double balanceIngresos() {
        return this.totalIngresos - totalGastos;
    }

    public double getTotalIngresos() {
        return totalIngresos;
    }

    public double getTotalGastos() {
        return totalGastos;
    }
}
