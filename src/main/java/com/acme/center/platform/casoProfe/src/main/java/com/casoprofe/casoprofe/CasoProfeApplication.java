package com.casoprofe.casoprofe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing

@SpringBootApplication
public class CasoProfeApplication {

    public static void main(String[] args) {
        SpringApplication.run(CasoProfeApplication.class, args);
    }

}
