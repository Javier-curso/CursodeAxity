package com.park.dinosaur_park.service;

import com.park.dinosaur_park.model.visit.Tourist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ZoneService {

    private final FinantialService finantialService;

    private final Map<String, Integer> zoneOcupada = new HashMap<>();
    private final Map<String, Integer> limitZone = new HashMap<>();

    @Autowired
    public ZoneService(FinantialService finantialService) {
        this.finantialService = finantialService;
        initZoneLimits();
    }

    private void initZoneLimits() {
        limitZone.put("BAÑOS", 5);
        limitZone.put("OBSERVATORIO", 20);
        limitZone.put("CENTRAL", 100);

        zoneOcupada.put("BAÑOS", 0);
        zoneOcupada.put("OBSERVATORIO", 0);
        zoneOcupada.put("CENTRAL", 0);
    }

    public void visitaZone(Tourist tourist, String zoneElegido) {
        String zone = zoneElegido.toUpperCase();

        if (!limitZone.containsKey(zone)) {
            return;
        }

        int zoneOcupa = zoneOcupada.get(zone);
        int maxCapacity = limitZone.get(zone);

        if (zoneOcupa >= maxCapacity) {
            System.out.println("La zona " + zoneElegido + " ya superó su capacidad y " + tourist.getName() + " se está frustando");
            tourist.reducirSatisfaccion(15);
            return;
        }

        zoneOcupada.put(zone, zoneOcupa + 1);

        switch (zone) {
            case "CENTRAL":
                if (tourist.getPresupuestoActual() >= 25.0) {
                    finantialService.regConsumo(tourist, "SOUVENIR", 25.0);
                    tourist.aumentarSatisfaccion(10);
                }
                break;
            case "BAÑOS":
                if (tourist.getPresupuestoActual() >= 40.0) {
                    finantialService.regConsumo(tourist, "Servicio Premium", 40.0);
                    tourist.aumentarSatisfaccion(25);
                } else {
                    System.out.println("BAÑOS: El turista " + tourist.getName() + "usó el baño no premium");
                }
                break;

            case "OBSERVATORIO":
                double costoMirador = 30.0;
                if (tourist.getPresupuestoActual() >= costoMirador) {
                    finantialService.regConsumo(tourist, "MIRADOR", costoMirador);
                    tourist.aumentarSatisfaccion(5);
                } else {
                    tourist.reducirSatisfaccion(25);
                }
                break;
        }
    }

    public void liberarZone(String zonaOrig) {
        String key = zonaOrig.toUpperCase();
        if (zoneOcupada.containsKey(key) && zoneOcupada.get(key) > 0) {
            zoneOcupada.put(key, zoneOcupada.get(key) - 1);

        }
    }
}
