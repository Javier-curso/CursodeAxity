package com.park.dinosaur_park.model.worker;

public class Worker {
    private final String id;
    private final String name;
    private final String role;
    private boolean isAvaible;

    public Worker(String id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.isAvaible = true;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public boolean isAvaible() {
        return isAvaible;
    }

    public void setAvaible(boolean avaible) {
        isAvaible = avaible;
    }
}
