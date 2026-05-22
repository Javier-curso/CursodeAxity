package com.park.dinosaur_park.model.visit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tourist")
public class Tourist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "internal_id")
    private Long InternalId;
    private String id;
    private String name;
    private double dineroInicial;
    private double presupuestoActual;
    private double totalGastado;
    private int satisfaccion;
    private int pasaEntrada;
    private Integer pasaSalida;

    public Tourist() {
    }

    public Tourist(String id, String name, String uniqueId, double dineroInicial, int pasaEntrada) {
        this.id = id;
        this.name = name;
        this.dineroInicial = dineroInicial;
        this.presupuestoActual = dineroInicial;
        this.totalGastado = 0.0;
        this.satisfaccion = 100;
        this.pasaEntrada = pasaEntrada;
        this.pasaSalida = null;
    }

    public void comprarItem(double monto) {
        this.presupuestoActual = this.presupuestoActual - monto;
        this.totalGastado = this.totalGastado + monto;
    }

    public void pasarSalida(int pasaSalida) {
        this.pasaSalida = pasaSalida;
    }

    public void reducirSatisfaccion(int puntos) {
        this.satisfaccion = this.satisfaccion - puntos;
        if (this.satisfaccion < 0) this.satisfaccion = 0;
    }

    public void aumentarSatisfaccion(int puntos) {
        this.satisfaccion = this.satisfaccion + puntos;
        if (this.satisfaccion >= 100) this.satisfaccion = 100;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getDineroInicial() {
        return dineroInicial;
    }

    public double getPresupuestoActual() {
        return presupuestoActual;
    }

    public double getTotalGastado() {
        return totalGastado;
    }

    public void setSatisfaccion(int satisfaccion) {
        this.satisfaccion = satisfaccion;
    }

    public int getSatisfaccion() {
        return this.satisfaccion;
    }

    public int getPasaEntrada() {
        return pasaEntrada;
    }

    public Integer getPasaSalida() {
        return pasaSalida;
    }
}
