package com.park.dinosaur_park.service;

import com.park.dinosaur_park.event.Event;
import com.park.dinosaur_park.event.EventType;
import com.park.dinosaur_park.model.visit.Tourist;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkService {

    public void cargarEvento(Event event, List<Tourist> tourists) {
        if (event == null || tourists == null) return;
        System.out.println("Ha ocurrido el evento: " + event.getTimesevent() + event.getDescription());
        EventType tipo = event.getType();

        for (Tourist tourist : tourists) {
            satisfactionimpact(tourist, tipo);
        }
    }

    public void satisfactionimpact(Tourist tourist, EventType tipoEvento) {
        if (tourist == null || tipoEvento == null) return;
        int puntos = tipoEvento.getImpactSatisfaction();
        if (puntos < 0) {
            tourist.reducirSatisfaccion(Math.abs(puntos));
        } else {
            tourist.aumentarSatisfaccion(puntos);
        }
    }
}
