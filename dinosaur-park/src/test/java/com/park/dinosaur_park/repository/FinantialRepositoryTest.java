package com.park.dinosaur_park.repository;

import com.park.dinosaur_park.config.AppConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FinantialRepositoryTest {
    @Mock
    private AppConfig appConfig;

    @Mock
    private Connection connection;

    @Mock
    private PreparedStatement preparedStatement;

    private FinantialRepository finantialRepository;

    @BeforeEach
    void setp() {
        finantialRepository = new FinantialRepository(appConfig);

        when(appConfig.getDbUrl()).thenReturn("jdbc:mock:url");
        when(appConfig.getDbUser()).thenReturn("user");
        when(appConfig.getDbPassword()).thenReturn("pass");
    }

    @Test
    public void transactionSucessTest() {
        try (MockedStatic<DriverManager> mockedDriverManager = mockStatic(DriverManager.class)) {
            mockedDriverManager.when(() -> DriverManager.getConnection(anyString(), anyString(), anyString()))
                    .thenReturn(connection);

            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            finantialRepository.saveTransaction("INGRESO", "VENTA", 1500.50);

            verify(preparedStatement).setString(1, "INGRESO");
            verify(preparedStatement).setString(2, "VENTA");
            verify(preparedStatement).setDouble(3, 1500.50);
            verify(preparedStatement, times(1)).executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void saveTransactionExceptionTest() throws SQLException {
        try (MockedStatic<DriverManager> mockedDriveManager = mockStatic(DriverManager.class)) {
            mockedDriveManager.when(() ->
                            DriverManager.getConnection(anyString(), anyString(), anyString()))
                    .thenAnswer(invocation -> {
                        throw new SQLException("Error de conexión");
                    });

            finantialRepository.saveTransaction("GASTO", "REPARACIÓN", 500.0);

            verifyNoInteractions(connection);
        }

    }

}