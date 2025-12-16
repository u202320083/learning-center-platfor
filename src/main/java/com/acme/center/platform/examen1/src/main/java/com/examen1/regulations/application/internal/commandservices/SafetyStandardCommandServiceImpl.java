package com.examen1.regulations.application.internal.commandservices;

import com.examen1.regulations.domain.model.aggregates.SafetyStandard;
import com.examen1.regulations.domain.model.commands.SeedSafetyStandardsCommand;
import com.examen1.regulations.domain.services.SafetyStandardCommandService;
import com.examen1.regulations.infrastructure.persistence.jpa.repositories.SafetyStandardRepository;
import org.springframework.stereotype.Service;


@Service
public class SafetyStandardCommandServiceImpl implements SafetyStandardCommandService {
    private final SafetyStandardRepository safetyStandardRepository;

    public SafetyStandardCommandServiceImpl(SafetyStandardRepository safetyStandardRepository) {
        this.safetyStandardRepository = safetyStandardRepository;
    }

    @Override
    public void handle(SeedSafetyStandardsCommand command){
        seedSafetyStandartIfNotExists("TRACK", "rail_aligment", -2.0, 2.0);

        seedSafetyStandartIfNotExists("TRACK", "gauge_width", 1433.0, 1437.0);

        seedSafetyStandartIfNotExists("SWITCH", "point_position", 0.0, 5.0);

        seedSafetyStandartIfNotExists("BRIDGE", "vibration_level", 0.0, 1.5);

    }

    public void seedSafetyStandartIfNotExists(String infrastructureType, String parameter, double minAcceptableValue, double maxAcceptableValue){
        if(!safetyStandardRepository.existsByInfrastructureTypeAndParameter(infrastructureType, parameter)){
            var safetyStandard = new SafetyStandard(infrastructureType, parameter, minAcceptableValue, maxAcceptableValue);
            safetyStandardRepository.save(safetyStandard);
        }
    }
}
