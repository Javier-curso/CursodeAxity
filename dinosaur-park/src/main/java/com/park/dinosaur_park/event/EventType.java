package com.park.dinosaur_park.event;

public enum EventType {
    DINOSAUR_ESCAPE(-50),
    POWER_OUTAGE(-30),
    TIME_OFFERS(20),
    FAILURE_VEHICLE(-40),
    STORM_CLIMATE(-25);

    private final int impactSatisfaction;

    EventType(int impactSatisfaction) {
        this.impactSatisfaction = impactSatisfaction;
    }

    public int getImpactSatisfaction() {
        return impactSatisfaction;
    }
}
