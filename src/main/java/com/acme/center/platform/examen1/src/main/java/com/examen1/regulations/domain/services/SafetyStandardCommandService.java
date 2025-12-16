package com.examen1.regulations.domain.services;

import com.examen1.regulations.domain.model.commands.SeedSafetyStandardsCommand;

public interface SafetyStandardCommandService {

    void handle(SeedSafetyStandardsCommand command);
}
