package com.dgp.turismomvc;

import com.dgp.turismomvc.config.AdminCredentialsProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Punto de entrada de la aplicación.
 */
@SpringBootApplication
@EnableConfigurationProperties(AdminCredentialsProperties.class)
public class TurismomvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(TurismomvcApplication.class, args);
    }
}
