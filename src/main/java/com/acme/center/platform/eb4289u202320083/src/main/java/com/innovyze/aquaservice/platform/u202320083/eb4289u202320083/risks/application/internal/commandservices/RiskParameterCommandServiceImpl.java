package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.application.internal.commandservices;

import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.aggregate.RiskParameter;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.model.commands.SeedRiskParameterCommand;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.domain.services.RiskParameterCommandService;
import com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.risks.infrastructure.persistence.jpa.repositories.RiskParameterRepository;
import org.springframework.stereotype.Service;

/**
 * Implementation of the RiskParameterCommandService interface.
 * <p>This class is responsible for handling the commands related to the RiskParameter aggregate. It requires a RiskParameterRepository.</p>
 * @see RiskParameterCommandService
 * @see RiskParameterRepository
 */
@Service
public class RiskParameterCommandServiceImpl implements RiskParameterCommandService {
    private final RiskParameterRepository riskParameterRepository;

    /**
     * Constructor of the class.
     * @param riskParameterRepository the repository to be used by the class.
     */
    public RiskParameterCommandServiceImpl(RiskParameterRepository riskParameterRepository) {
        this.riskParameterRepository = riskParameterRepository;
    }

    // inherit javadoc
    @Override
    public void handle(SeedRiskParameterCommand command) {
        if (!riskParameterRepository.existsByInfrastructureTypeAndFailureType("WATER_PIPE", "burst")) {
            riskParameterRepository.save(new RiskParameter("WATER_PIPE", "burst", 0.0, 100.0, 75.0));
        }
        if (!riskParameterRepository.existsByInfrastructureTypeAndFailureType("SEWER_LINE", "overflow")) {
            riskParameterRepository.save(new RiskParameter("SEWER_LINE", "overflow", 0.0, 50.0, 40.0));
        }
        if (!riskParameterRepository.existsByInfrastructureTypeAndFailureType("PUMPING_STATION", "mechanical_failure")) {
            riskParameterRepository.save(new RiskParameter("PUMPING_STATION", "mechanical_failure", 0.0, 10.0, 8.0));
        }
        if (!riskParameterRepository.existsByInfrastructureTypeAndFailureType("RESERVOIR", "structural_crack")) {
            riskParameterRepository.save(new RiskParameter("RESERVOIR", "structural_crack", 0.0, 200.0, 150.0));
        }
    }
}
