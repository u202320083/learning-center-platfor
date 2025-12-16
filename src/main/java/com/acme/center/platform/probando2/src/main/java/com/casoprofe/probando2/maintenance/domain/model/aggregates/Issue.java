package com.casoprofe.probando2.maintenance.domain.model.aggregates;

import com.casoprofe.probando2.maintenance.domain.model.commands.CreateIssueCommand;
import com.casoprofe.probando2.maintenance.domain.model.valueobjects.IssueType;
import com.casoprofe.probando2.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.casoprofe.probando2.shared.domain.model.valueobjects.FirstStudentBusVin;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;

import java.util.Date;

/**
 * Issue Aggregate Root
 * <p>
 * Represents an issue reported for a bus in the FIRSTstudent fleet.
 * Issues can be of different types such as fuel efficiency problems,
 * wheel alignment issues, electrical failures, or other problems.
 * </p>
 *
 * @author Carlos Flores
 */
@Getter
@Entity
public class Issue extends AuditableAbstractAggregateRoot<Issue> {

    @Embedded
    @Column(name = "first_student_bus_vin", nullable = false)
    private FirstStudentBusVin firstStudentBusVin;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private IssueType issueType;

    @Column(nullable = false)
    private Date registeredAt;

    /**
     * Default constructor required by JPA
     */
    public Issue() {
    }

    /**
     * Constructor from CreateIssueCommand
     *
     * @param command the command containing issue data
     */
    public Issue(CreateIssueCommand command) {
        this.firstStudentBusVin = new FirstStudentBusVin(command.firstStudentBusVin());
        this.issueType = command.issueType();
        this.registeredAt = new Date(); // Auto-generated at registration time
    }

    /**
     * Gets the firstStudentBusVin as a String
     *
     * @return the VIN as a string
     */
    public String getFirstStudentBusVinAsString() {
        return firstStudentBusVin.firstStudentBusVin();
    }
}

