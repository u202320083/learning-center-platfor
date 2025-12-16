package com.examen1.inspections.domain.services;


import com.examen1.inspections.domain.model.aggregate.InspectionRecord;
import com.examen1.inspections.domain.model.commands.CreateInspectionRecordCommand;

import java.util.Optional;

/**
 * Inspection Record Command Service
 * <p>
 * Interface for handling inspection record commands.
 * </p>
 *
 * @author [Your Name]
 */
public interface InspectionRecordCommandService {
    /**
     * Handles the create inspection record command
     *
     * @param command the create command
     * @return an Optional containing the created inspection record
     */
    Optional<InspectionRecord> handle(CreateInspectionRecordCommand command);
}

