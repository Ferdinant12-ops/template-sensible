package com.sensibo.platform.u20241a290;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Main entry point for the Sensibo Climate Control registry RESTful API.
 * Enables JPA auditing so aggregate roots keep track of creation and update dates.
 *
 * @author Incognito
 */
@SpringBootApplication
@EnableJpaAuditing
public class Pc211990u20241a290Application {

    /**
     * Bootstraps the Spring Boot application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(Pc211990u20241a290Application.class, args);
    }

}
