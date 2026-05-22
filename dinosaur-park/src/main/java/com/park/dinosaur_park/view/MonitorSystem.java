package com.park.dinosaur_park.view;

import com.park.dinosaur_park.event.Event;
import com.park.dinosaur_park.event.EventHandler;
import com.park.dinosaur_park.event.EventType;
import com.park.dinosaur_park.patterns.MonitorListener;
import com.park.dinosaur_park.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MonitorSystem extends MonitorListener {
    @Autowired
    public MonitorSystem(EventRepository eventRepository, EventHandler eventHandler) {
        super(eventRepository);
        eventHandler.registerListener(this);
    }

    @Override
    public void onEventTrigger(Object eventObject) {
        if (eventObject instanceof Event) {
            Event event = (Event) eventObject;

            System.out.println("....................................");
            System.out.println("BIENVENIDO AL SISTEMA DE MONITOREO");
            System.out.println("Hora del evento : " + event.getTimesevent());
            System.out.println("Tipo de riesgo  : " + event.getType());
            System.out.println("Descripción     : " + event.getDescription());
            super.onEventTrigger(eventObject);

            evaluateActions(event.getType());
        }
    }

    private void evaluateActions(EventType type) {
        switch (type) {
            case DINOSAUR_ESCAPE:
                System.out.println("[MONITOR] Activando protocolo de seguridad y evacuación");
                break;
            case POWER_OUTAGE:
                System.out.println("[MONITOR] Activando generador auxiliar");
                break;
            case FAILURE_VEHICLE:
                System.out.println("[MONITOR] El personal se dirige a atender el vehículo afectado");
                break;
            default:
                break;
        }
    }
}

