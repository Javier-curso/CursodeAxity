package com.park.dinosaur_park.model.dinosaur;

public class Dinosaur {
    private final String id;
    private final String type;
    private final String dinosaurCategory;
    private String status;

    public Dinosaur(String id, String type, String dinosaurCategory) {
        this.id = id;
        this.type = type;
        this.dinosaurCategory = dinosaurCategory;
        this.status = "CONTROLADO";
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getDinosaurCategory() {
        return dinosaurCategory;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
