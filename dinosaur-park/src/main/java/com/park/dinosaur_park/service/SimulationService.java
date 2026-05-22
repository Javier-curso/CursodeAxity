package com.park.dinosaur_park.service;

import com.park.dinosaur_park.config.AppConfig;
import com.park.dinosaur_park.event.Event;
import com.park.dinosaur_park.event.EventHandler;
import com.park.dinosaur_park.event.EventType;
import com.park.dinosaur_park.model.dinosaur.Dinosaur;
import com.park.dinosaur_park.model.visit.Tourist;
import com.park.dinosaur_park.patterns.DinosaurFactory;
import com.park.dinosaur_park.repository.EventRepository;
import com.park.dinosaur_park.repository.TouristRepository;
import com.park.dinosaur_park.view.ConsoleView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class SimulationService {

    private final ConsoleView consoleView;
    private final EventRepository eventRepository;
    private final DinosaurFactory dinosaurFactory;
    private final ParkService parkService;
    private final EventHandler eventHandler;
    private final FinantialService finantialService;
    private final ZoneService zoneService;
    private final AppConfig appConfig;

    private final List<Tourist> activeTourist = new ArrayList<>();
    private final List<Dinosaur> dinosaurs = new ArrayList<>();
    private final Random random = new Random();

    private int currentEnergy;
    private int currentStep = 0;
    private boolean isRunning = true;
    private final TouristRepository touristRepository;

    @Autowired
    public SimulationService(EventHandler eventHandler, FinantialService finantialService, ZoneService zoneService, ParkService parkService, DinosaurFactory dinosaurFactory, AppConfig appConfig, TouristRepository touristRepository, EventRepository eventRepository, ConsoleView consoleView) {
        this.eventHandler = eventHandler;
        this.finantialService = finantialService;
        this.zoneService = zoneService;
        this.parkService = parkService;
        this.dinosaurFactory = dinosaurFactory;
        this.appConfig = appConfig;
        this.touristRepository = touristRepository;
        this.eventRepository = eventRepository;
        this.consoleView = consoleView;

    }

    public void startSimulator() {
        consoleView.mostrarStartSimulation();
        System.out.println("::::::::::La simulación del parque de Dinosaurios está iniciando:::::::");
        this.currentEnergy = appConfig.getIntProperty("park.starts.energy");
        this.dinosaurs.addAll(dinosaurFactory.createDinosaur());

        int totalTouristTarget = appConfig.getIntProperty("tourists.count");
        double precioTicket = 15.0;
        while (isRunning && currentStep < 15) {
            currentStep++;
            System.out.println("PASO DE SIMULACION #" + currentStep);

            finantialService.regGasto("ENERGÍA", 50.0);
            finantialService.regGasto("MANTENIMIENTO", 30.0);
            this.currentEnergy = Math.max(0, this.currentEnergy - 5);

            if (activeTourist.size() < totalTouristTarget) {
                System.out.println("Están llegando nuevos turístas al parque");
                for (int i = 0; i < 5; i++) {
                    if (activeTourist.size() >= totalTouristTarget) break;

                    String uniqueId = "turistid" + (activeTourist.size() + 1);
                    Tourist newTourist = new Tourist(uniqueId, "Visitante", uniqueId, 150.0, currentStep);
                    touristRepository.save(newTourist);

                    finantialService.ventaBoleto(newTourist, precioTicket);
                    activeTourist.add(newTourist);
                }
            }
            evaluacionEventosAleatorios();
            for (Tourist tourist : activeTourist) {
                if (tourist.getPasaSalida() == null) {
                    tourist.reducirSatisfaccion(5);
                    String[] optionZone = {"CENTRAL", "BAÑOS", "OBSERVATORIO"};
                    String zoneElection = optionZone[random.nextInt(optionZone.length)];

                    zoneService.visitaZone(tourist, zoneElection);
                    zoneService.liberarZone(zoneElection);

                    if (tourist.getPresupuestoActual() < 15.0 || tourist.getSatisfaccion() <= 20) {
                        tourist.pasarSalida(currentStep);
                        System.out.println("[El Turista está saliendo: " + tourist.getName() + " y se dirige a la salida con una satisfacción de" + tourist.getSatisfaccion() + "%.");
                    }
                }
            }
            try {
                Thread.sleep(1200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("=======SIMULACIÓN COMPLETADA===");
        System.out.println("Balance final: $" + finantialService.balanceIngresos());

    }

    private void evaluacionEventosAleatorios() {
        double aleat = random.nextDouble();

        if (random.nextDouble() < appConfig.getDoubleProperty("probability.vehicle_failure")) {
            String id = "Vehículo- " + random.nextInt(10);
            EventType type = EventType.FAILURE_VEHICLE;
            eventHandler.triggerEvent(new Event(type, "Fallo en: " + id, id));
            for (Tourist t : activeTourist) {
                t.setSatisfaccion(t.getSatisfaccion() + type.getImpactSatisfaction());
                touristRepository.save(t);
            }
        }

        if (aleat < appConfig.getDoubleProperty("probability.escape_dinosaur")) {
            Dinosaur escaped = dinosaurs.get(random.nextInt(dinosaurs.size()));
            escaped.setStatus("ESCAPÓ");
            String description = "¡SE ACTIVA EMERGENCIA!. El " + escaped.getDinosaurCategory() +
                    " con ID " + escaped.getId() + "SE INICIA EVACUACIÓN";
            Event nuevoEvento = new Event(EventType.DINOSAUR_ESCAPE, description);
            eventHandler.triggerEvent(nuevoEvento);
            return;

        }
        if (random.nextDouble() < appConfig.getDoubleProperty("probability.light_out")) {
            Event nuevoEvento = new Event(EventType.POWER_OUTAGE, "Apagón detectado");
            eventHandler.triggerEvent(nuevoEvento);
            this.currentEnergy = Math.max(0, this.currentEnergy - 25);
            return;
        }
        if (random.nextDouble() < appConfig.getDoubleProperty("probability.storm")) {
            Event nuevoEvento = new Event(EventType.STORM_CLIMATE, "Tomenta intensa");
            eventHandler.triggerEvent(nuevoEvento);
        }


    }
}
