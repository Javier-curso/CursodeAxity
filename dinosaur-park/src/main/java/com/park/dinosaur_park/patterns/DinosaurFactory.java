package com.park.dinosaur_park.patterns;

import com.park.dinosaur_park.config.AppConfig;
import com.park.dinosaur_park.model.dinosaur.Dinosaur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DinosaurFactory {
    private final AppConfig appConfig;

    @Autowired
    public DinosaurFactory(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    public List<Dinosaur> createDinosaur() {
        List<Dinosaur> population = new ArrayList<>();

        int carnivoresCount = appConfig.getIntProperty("dinosaurs.carnivores");
        int herbivoresCount = appConfig.getIntProperty("dinosaurs.herbivores");

        for (int i = 1; i <= carnivoresCount; i++) {
            String id = "Dinosaurio Carnivoro" + i;
            String dinosaurCategory = (i % 2 == 0) ? "Velociraptor" : "T-Rex";
            population.add(new Dinosaur(id, dinosaurCategory, "Es Carnivoro"));

        }
        for (int i = 1; i <= herbivoresCount; i++) {
            String id = "Dinosaurio herbívoro" + i;
            String dinosaurCategory = (i % 2 == 0) ? "Triceraptor" : "Anklyosaurio";

            population.add(new Dinosaur(id, dinosaurCategory, "Es herbívoro"));
        }
        System.out.println("Se ha guardado correctamente los dinosaurios del parque con un total de: " + population.size() + " dinosaurios");

        return population;
    }
}
