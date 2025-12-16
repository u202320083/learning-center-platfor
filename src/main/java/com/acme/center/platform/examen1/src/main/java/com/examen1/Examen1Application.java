package com.examen1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication

@EnableJpaAuditing
public class Examen1Application {

    public static void main(String[] args) {
        SpringApplication.run(Examen1Application.class, args);
    }

}
