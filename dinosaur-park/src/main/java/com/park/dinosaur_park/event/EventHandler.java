package com.park.dinosaur_park.event;

import com.park.dinosaur_park.patterns.MonitorListener;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EventHandler {

    private final List<MonitorListener> listeners = new ArrayList<>();

    public EventHandler() {
    }

    public void registerListener(MonitorListener listener) {
        this.listeners.add(listener);
    }

    public void triggerEvent(Event event) {
        for (MonitorListener listener : listeners) {
            listener.onEventTrigger(event);
        }
    }

}
