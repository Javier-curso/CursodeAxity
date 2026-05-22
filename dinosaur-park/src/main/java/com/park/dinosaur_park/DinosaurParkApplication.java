package com.park.dinosaur_park;

import com.park.dinosaur_park.repository.EventsRepository;
import com.park.dinosaur_park.service.SimulationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile;

import java.util.Scanner;

@SpringBootApplication
@Profile("!test")
public class DinosaurParkApplication implements CommandLineRunner {
    @Autowired
    private SimulationService simulationService;

    @Autowired
    private EventsRepository eventsRepository;

    public static void main(String[] args) {
        SpringApplication.run(DinosaurParkApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("--------------------------------------------------------");
            System.out.println("--------BIENVENIDO AL MENÚ PRINCIPAL DE JURASSIC APP----");
            System.out.println("--------------------------------------------------------");
            System.out.println("1. Inicia la simulación del parque");
            System.out.println("2. Consulta el historial de eventos");
            System.out.println("3. Salir");
            System.out.println("Elige una opción: ");

            String option = scanner.nextLine();
            switch (option) {
                case "1":
                    System.out.println("Iniciando la simulación de Jurassic App");
                    simulationService.startSimulator();
                    break;
                case "2":
                    eventsRepository.historialEvent();
                    break;
                case "3":
                    System.out.println("Jurassic Park Simulator se está cerrando. Nos vemos pronto");
                    exit = true;
                    break;
                default:
                    System.out.println("Opción no valida. Por favor selecciona una opción correcta");
                    break;
            }
        }
    }

}
