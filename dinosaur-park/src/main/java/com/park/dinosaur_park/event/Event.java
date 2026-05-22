package com.park.dinosaur_park.event;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "simulation_events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    @Column(name = "event_type")
    private EventType type;
    private String description;
    @Column(name = "timesevent")
    private LocalDateTime timesevent;
    @Column(name = "related_entity_id")
    private String relatedEntityId;

    protected Event() {
    }

    public Event(EventType type, String description) {
        this.type = type;
        this.description = description;
        this.timesevent = LocalDateTime.now();
    }

    public Event(EventType type, String description, String relatedEntityId) {
        this(type, description);
        this.relatedEntityId = relatedEntityId;
    }

    public EventType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getTimesevent() {
        return timesevent;
    }

    public String getRelatedEntityId() {
        return relatedEntityId;
    }

    public void setRelatedEntityId(String relatedEntityId) {
        this.relatedEntityId = relatedEntityId;
    }
}

