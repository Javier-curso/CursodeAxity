package com.park.dinosaur_park.event;

import com.park.dinosaur_park.patterns.MonitorListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class EventHandlerTest {

    private EventHandler eventHandler;
    private MonitorListener monitorListener;

    @BeforeEach
    void setUp() {
        eventHandler = new EventHandler();
        monitorListener = Mockito.mock(MonitorListener.class);
    }

    @Test
    public void eventSuccessTest() {
        eventHandler.registerListener(monitorListener);
        Event event = new Event(EventType.DINOSAUR_ESCAPE, "Test example");
        eventHandler.triggerEvent(event);
        verify(monitorListener, times(1)).onEventTrigger(event);
    }

    @Test
    public void multipleEventSucessTest() {
        MonitorListener monitorListener2 = Mockito.mock(MonitorListener.class);
        eventHandler.registerListener(monitorListener);
        eventHandler.registerListener(monitorListener2);

        Event event = new Event(EventType.DINOSAUR_ESCAPE, "Múltiples test");
        eventHandler.triggerEvent(event);

        verify(monitorListener, times(1)).onEventTrigger(event);
        verify(monitorListener2, times(1)).onEventTrigger(event);

    }

}