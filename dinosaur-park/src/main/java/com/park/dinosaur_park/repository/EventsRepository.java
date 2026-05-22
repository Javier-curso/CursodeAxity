package com.park.dinosaur_park.repository;

import com.park.dinosaur_park.config.AppConfig;
import com.park.dinosaur_park.event.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

@Repository
public class EventsRepository {

    private final AppConfig appConfig;

    @Autowired
    public EventsRepository(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    public void save(Event event) {

        String sql = "INSERT INTO simulation_events (event_type, description, timesevent) VALUES(?,?,?)";

        try (Connection connection = DriverManager.getConnection(
                appConfig.getDbUrl(),
                appConfig.getDbUser(),
                appConfig.getDbPassword()); PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, event.getType().name());
            pstmt.setString(2, event.getDescription());
            pstmt.setTimestamp(3, Timestamp.valueOf(event.getTimesevent()));

            pstmt.executeUpdate();
            System.out.println("El evento se ha guardado exitosamente");


        } catch (SQLException e) {
            System.err.println("No se pudo guardar el evento " + e.getMessage());
        }
    }

    public void historialEvent() {
        System.out.println("Verificación de que ingresa a historialEvent");
        System.out.println("Valor de dburl " + appConfig.getDbUrl());
        System.out.println("Valor de dbUser: " + appConfig.getDbUser());
        String sql = "SELECT event_type, description, timesevent FROM public.simulation_events ORDER BY timesevent DESC";
        try {
            String url = appConfig.getDbUrl();
            System.out.println("Se está usando la url de la base de datos");

            try (Connection connection = DriverManager.getConnection(
                    appConfig.getDbUrl(), appConfig.getDbUser(), appConfig.getDbPassword());
                 PreparedStatement pstmt = connection.prepareStatement(sql);
                 ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    System.out.println("[" + rs.getTimestamp("timesevent") + "]"
                            + rs.getString("event_type") + ":" + rs.getString("description"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al leer el historial: " + e.getMessage());
            e.printStackTrace();
        }
    }
}


