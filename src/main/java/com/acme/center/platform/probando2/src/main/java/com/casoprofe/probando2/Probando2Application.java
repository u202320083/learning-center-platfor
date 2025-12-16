package com.casoprofe.probando2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing

@SpringBootApplication
public class Probando2Application {

    public static void main(String[] args) {
        SpringApplication.run(Probando2Application.class, args);
    }

}
