package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.application.internal.eventhandlers;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.commands.SeedRiskParameterCommand;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.services.RiskParameterCommandService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * ApplicationReadyEventHandler class
 * This class is used to handle the ApplicationReadyEvent
 */
@Service
public class ApplicationReadyEventHandler {
    private final RiskParameterCommandService riskParameterCommandService;
    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationReadyEventHandler.class);

    public ApplicationReadyEventHandler(RiskParameterCommandService riskParameterCommandService) {
        this.riskParameterCommandService = riskParameterCommandService;
    }

    /**
     * Handle the ApplicationReadyEvent
     * This method is used to seed the risk parameters
     * @param event the ApplicationReadyEvent the event to handle
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        LOGGER.info("Starting to verify if risk parameters seeding is needed for {} at {}", applicationName, currentTimestamp());
        var seedRiskParameterCommand = new SeedRiskParameterCommand();
        riskParameterCommandService.handle(seedRiskParameterCommand);
        LOGGER.info("Risk parameters seeding verification finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
