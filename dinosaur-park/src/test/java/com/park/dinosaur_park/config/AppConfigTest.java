package com.park.dinosaur_park.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.core.env.Environment;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class AppConfigTest {
    private AppConfig appConfig;
    private Environment environment;

    @BeforeEach
    void setUp() {
        appConfig = new AppConfig();
        environment = Mockito.mock(Environment.class);

        ReflectionTestUtils.setField(appConfig, "env", environment);
        ReflectionTestUtils.setField(AppConfig.class, "instance", appConfig);
    }

    @Test
    public void getIntPropertySuccessTest() {
        when(environment.getProperty("config.test.int")).thenReturn("100");
        int resultado = appConfig.getIntProperty("config.test.int");
        assertEquals(100, resultado);
    }

    @Test
    public void getDoublePropertySuccessTest() {
        when(environment.getProperty("config.test.double")).thenReturn("0.06");
        double resultado = appConfig.getDoubleProperty("config.test.double");
        assertEquals(0.05, resultado, 0.1);
    }
}