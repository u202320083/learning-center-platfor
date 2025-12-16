package com.casoprofe.casoprofe.classifications.application.internal.commandservices;

import com.casoprofe.casoprofe.classifications.domain.model.aggregates.Classification;
import com.casoprofe.casoprofe.classifications.domain.model.commands.SeedClassificationsCommand;
import com.casoprofe.casoprofe.classifications.domain.services.ClassificationCommandService;
import com.casoprofe.casoprofe.classifications.infrastructure.persistence.jpa.repositories.ClassificationRepository;
import org.springframework.stereotype.Service;

/**
 * Implementation of the ClassificationCommandService interface.
 * <p>This class is responsible for handling the commands related to the Classification aggregate. It requires a ClassificationRepository.</p>
 * @see ClassificationCommandService
 * @see ClassificationRepository
 * @since 1.0
 */
@Service
public class ClassificationCommandServiceImpl implements ClassificationCommandService {
    private final ClassificationRepository classificationRepository;

    /**
     * Constructor of the class.
     * @param classificationRepository the repository to be used by the class.
     */
    public ClassificationCommandServiceImpl(ClassificationRepository classificationRepository) {
        this.classificationRepository = classificationRepository;
    }

    // inherited javadoc
    @Override
    public void handle(SeedClassificationsCommand command) {
        // Seed the 18 predefined classifications
        String[] actionTypes = {"Analgesics", "Antiinflammatories", "Antiallergics", "Antibiotics", "Antivirals", "Antifungals"};
        String[] legalTypes = {"OTC", "Prescription medications", "Specially controlled medications"};
        
        for (String actionType : actionTypes) {
            for (String legalType : legalTypes) {
                if (!classificationRepository.existsByActionTypeAndLegalType(actionType, legalType)) {
                    classificationRepository.save(new Classification(actionType, legalType));
                }
            }
        }
    }
}

