package com.dgp.turismomvc.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Propiedades del usuario ADMIN (in-memory) leídas desde variables del sistema.
 */
@ConfigurationProperties(prefix = "app.security.admin")
public record AdminCredentialsProperties(String username, String password) {}
