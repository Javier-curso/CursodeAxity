package com.park.dinosaur_park.repository;

import com.park.dinosaur_park.config.AppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class FinantialRepository {
    private final AppConfig appConfig;

    @Autowired
    public FinantialRepository(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    public void saveTransaction(String type, String category, double amount) {
        String sql = "INSERT INTO finantial_transactions (type, category, amount) VALUES(?,?,?)";


        try (Connection connection = DriverManager.getConnection(
                appConfig.getDbUrl(),
                appConfig.getDbUser(),
                appConfig.getDbPassword());
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, type);
            pstmt.setString(2, category);
            pstmt.setDouble(3, amount);
            pstmt.executeUpdate();
            System.out.println("La transacción de ha guardado exitosamente");
        } catch (SQLException e) {
            System.err.println("No se pudo guardar la transacción. Revise el sistema: " + e.getMessage());
        }
    }


}
