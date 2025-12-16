package com.casoprofe.casoprofe.classifications.application.internal.eventhandlers;

import com.casoprofe.casoprofe.classifications.domain.model.commands.SeedClassificationsCommand;
import com.casoprofe.casoprofe.classifications.domain.services.ClassificationCommandService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * ApplicationReadyEventHandler class
 * This class is used to handle the ApplicationReadyEvent
 * @summary
 * This event handler seeds the classifications into the database when the application starts.
 * @since 1.0
 */
@Service
public class ApplicationReadyEventHandler {
    private final ClassificationCommandService classificationCommandService;
    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationReadyEventHandler.class);

    public ApplicationReadyEventHandler(ClassificationCommandService classificationCommandService) {
        this.classificationCommandService = classificationCommandService;
    }

    /**
     * Handle the ApplicationReadyEvent
     * This method is used to seed the classifications
     * @param event the ApplicationReadyEvent the event to handle
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        LOGGER.info("Starting to verify if classifications seeding is needed for {} at {}", applicationName, currentTimestamp());
        var seedClassificationsCommand = new SeedClassificationsCommand();
        classificationCommandService.handle(seedClassificationsCommand);
        LOGGER.info("Classifications seeding verification finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
