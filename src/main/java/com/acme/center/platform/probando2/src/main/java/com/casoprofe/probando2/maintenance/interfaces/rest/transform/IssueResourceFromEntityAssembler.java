package com.casoprofe.probando2.maintenance.interfaces.rest.transform;

import com.casoprofe.probando2.maintenance.domain.model.aggregates.Issue;
import com.casoprofe.probando2.maintenance.interfaces.rest.resources.IssueResource;

/**
 * Issue Resource From Entity Assembler
 * <p>
 * Assembler to convert Issue entity to IssueResource.
 * </p>
 *
 * @author Carlos Flores
 */
public class IssueResourceFromEntityAssembler {

    /**
     * Converts an Issue entity to an IssueResource
     *
     * @param entity the Issue entity
     * @return the IssueResource
     */
    public static IssueResource toResourceFromEntity(Issue entity) {
        return new IssueResource(
                entity.getId(),
                entity.getFirstStudentBusVinAsString(),
                entity.getIssueType(),
                entity.getRegisteredAt()
        );
    }
}

