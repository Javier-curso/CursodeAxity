package com.park.dinosaur_park.patterns;

import com.park.dinosaur_park.event.Event;
import com.park.dinosaur_park.repository.EventRepository;


public abstract class MonitorListener {
    protected final EventRepository eventRepository;

    public MonitorListener(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public void onEventTrigger(Object eventObject) {
        if (eventObject instanceof Event) {
            eventRepository.save((Event) eventObject);
        } else {
            System.out.println("Evento recibido: " + eventObject.getClass().getSimpleName());
        }
    }
}
