package com.examen1.regulations.application.internal.eventhandlers;


import com.examen1.regulations.domain.model.commands.SeedSafetyStandardsCommand;
import com.examen1.regulations.domain.services.SafetyStandardCommandService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import java.sql.Timestamp;

@Service
public class ApplicationReadyEventHandler {
    private final SafetyStandardCommandService safetyStandardCommandService;
    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationReadyEventHandler.class);

    public ApplicationReadyEventHandler(SafetyStandardCommandService safetyStandardCommandService) {
        this.safetyStandardCommandService = safetyStandardCommandService;
    }

    @EventListener
    public void on(ApplicationReadyEvent event){
        var applicationName = event.getApplicationContext().getId();
        LOGGER.info("Starting to seed safety standards for {} at {}", applicationName, currentTimestamp());
        var seedSafetyStandardsCommand = new SeedSafetyStandardsCommand();
        safetyStandardCommandService.handle(seedSafetyStandardsCommand);
        LOGGER.info("Safety standards seeding finished for {} at {}", applicationName, currentTimestamp());
    }
     private Timestamp currentTimestamp(){ return new Timestamp(System.currentTimeMillis()); }
}
