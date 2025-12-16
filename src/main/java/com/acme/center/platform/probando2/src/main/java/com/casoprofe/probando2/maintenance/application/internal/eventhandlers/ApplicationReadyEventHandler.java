package com.casoprofe.probando2.maintenance.application.internal.eventhandlers;

import com.casoprofe.probando2.maintenance.domain.model.commands.SeedThresholdsCommand;
import com.casoprofe.probando2.maintenance.domain.services.ThresholdCommandService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * Application Ready Event Handler
 * <p>
 * Handles the ApplicationReadyEvent to seed thresholds data when the application starts.
 * This ensures that the thresholds table is populated with the required initial data
 * as specified in the requirements.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class ApplicationReadyEventHandler {

    private final ThresholdCommandService thresholdCommandService;
    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationReadyEventHandler.class);

    /**
     * Constructor
     *
     * @param thresholdCommandService the threshold command service
     */
    public ApplicationReadyEventHandler(ThresholdCommandService thresholdCommandService) {
        this.thresholdCommandService = thresholdCommandService;
    }

    /**
     * Handles the ApplicationReadyEvent
     * <p>
     * This method seeds the thresholds data when the application is ready.
     * The data populated corresponds exactly to the table specified in the requirements.
     * </p>
     *
     * @param event the ApplicationReadyEvent
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        LOGGER.info("Starting to seed thresholds for {} at {}", applicationName, currentTimestamp());
        var seedThresholdsCommand = new SeedThresholdsCommand();
        thresholdCommandService.handle(seedThresholdsCommand);
        LOGGER.info("Thresholds seeding finished for {} at {}", applicationName, currentTimestamp());
    }

    /**
     * Gets the current timestamp
     *
     * @return the current timestamp
     */
    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
