package com.ofrsystem.calculation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CalculationServiceStarter {

    public static void main(String[] args) {
        SpringApplication.run(CalculationServiceStarter.class, args);
    }

}
