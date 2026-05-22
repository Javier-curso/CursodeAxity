package com.park.dinosaur_park.model.dinosaur;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class DinosaurTest {

    @Test
    public void constructorSucessTest() {
        String id = "Dinosaurio 1";
        String type = "Velociraptor";
        String category = "Carnivore";

        Dinosaur dinosaur = new Dinosaur(id, type, category);

        assertEquals(id, dinosaur.getId(), "El ID debería coincidir");
        assertEquals(type, dinosaur.getType(), "El tipo de dinosaurio debe coincidir");
        assertEquals(category, dinosaur.getDinosaurCategory(), "La cateogoría del dinosaurio debe coincidir");
    }

    @Test
    public void statusInitialSuccessTest() {
        Dinosaur dinosaur = new Dinosaur("Dinosario-001", "T-Rex", "Carnivore");
        assertNotNull(dinosaur, "Debe ser creada");
    }

}