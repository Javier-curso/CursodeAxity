package com.park.dinosaur_park.patterns;

import com.park.dinosaur_park.config.AppConfig;
import com.park.dinosaur_park.model.dinosaur.Dinosaur;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class DinosaurFactoryTest {

    private DinosaurFactory dinosaurFactory;
    private AppConfig appConfig;

    @BeforeEach
    void setUp() {
        appConfig = Mockito.mock(AppConfig.class);
        dinosaurFactory = new DinosaurFactory(appConfig);
    }

    @Test
    public void createDinosaurTest() {
        when(appConfig.getIntProperty("dinosaurs.carnivores")).thenReturn(2);
        when(appConfig.getIntProperty("dinosaurs.herbivores")).thenReturn(3);

        List<Dinosaur> result = dinosaurFactory.createDinosaur();
        assertEquals(5, result.size(), "El total de dinosaurios previstos son 5");
        assertEquals("Es Carnivoro", result.get(1).getDinosaurCategory());
        assertEquals("Es herbívoro", result.get(2).getDinosaurCategory());
    }

    @Test
    public void emptyDinosauriesTest() {
        when(appConfig.getIntProperty("dinosaurs.carnivores")).thenReturn(0);
        when(appConfig.getIntProperty("dinosaurs.herbivores")).thenReturn(0);

        List<Dinosaur> result = dinosaurFactory.createDinosaur();

        assertEquals(0, result.size());
    }

}