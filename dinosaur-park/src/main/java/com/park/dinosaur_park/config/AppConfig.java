package com.park.dinosaur_park.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class AppConfig {
    private static volatile AppConfig instance;
    @Value("${spring.datasource.url}")
    private String dbUrl;
    @Value("${spring.datasource.username}")
    private String dbUser;
    @Value("${spring.datasource.password}")
    private String dbPassword;

    @Autowired
    private Environment env;

    public AppConfig() {
    }

    public static AppConfig getInstance() {
        return instance;
    }

    @PostConstruct
    private void init() {
        instance = this;
    }

    public String getDbUrl() {
        return dbUrl;
    }

    public String getDbUser() {
        return dbUser;
    }

    public String getDbPassword() {
        return dbPassword;
    }

    public String getStringProperty(String key) {
        return env.getProperty(key);
    }

    public int getIntProperty(String key) {
        String value = env.getProperty(key);
        return (value != null) ? Integer.parseInt(value.trim()) : 0;
    }

    public double getDoubleProperty(String key) {
        String value = env.getProperty(key);
        return (value != null) ? Double.parseDouble(value.trim()) : 0.0;
    }
}
