package com.casoprofe.probando2.maintenance.application.acl;

import com.casoprofe.probando2.maintenance.domain.model.commands.CreateIssueCommand;
import com.casoprofe.probando2.maintenance.domain.model.queries.GetThresholdByFuelTankTypeQuery;
import com.casoprofe.probando2.maintenance.domain.model.valueobjects.IssueType;
import com.casoprofe.probando2.maintenance.domain.services.IssueCommandService;
import com.casoprofe.probando2.maintenance.domain.services.ThresholdQueryService;
import com.casoprofe.probando2.maintenance.interfaces.acl.MaintenanceContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Maintenance Context Facade Implementation
 * <p>
 * Implementation of {@link MaintenanceContextFacade} that provides access to maintenance
 * capabilities for other bounded contexts.
 * </p>
 *
 * @author Carlos Flores
 */
@Service
public class MaintenanceContextFacadeImpl implements MaintenanceContextFacade {

    private final ThresholdQueryService thresholdQueryService;
    private final IssueCommandService issueCommandService;

    /**
     * Constructor
     *
     * @param thresholdQueryService the threshold query service
     * @param issueCommandService the issue command service
     */
    public MaintenanceContextFacadeImpl(ThresholdQueryService thresholdQueryService,
                                         IssueCommandService issueCommandService) {
        this.thresholdQueryService = thresholdQueryService;
        this.issueCommandService = issueCommandService;
    }

    /**
     * Fetches threshold values by fuel tank type
     *
     * @param fuelTankType the fuel tank type (A, B, C, or D)
     * @return an Optional containing an array with [minAverage, maxAverage] if found, empty otherwise
     */
    @Override
    public Optional<Double[]> fetchThresholdValues(String fuelTankType) {
        var query = new GetThresholdByFuelTankTypeQuery(fuelTankType);
        var threshold = thresholdQueryService.handle(query);

        if (threshold.isEmpty()) {
            return Optional.empty();
        }

        var t = threshold.get();
        return Optional.of(new Double[]{t.getMinAverage(), t.getMaxAverage()});
    }

    /**
     * Creates a FUEL_EFFICIENCY issue for the specified bus VIN
     *
     * @param firstStudentBusVin the bus VIN
     */
    @Override
    public void createFuelEfficiencyIssue(String firstStudentBusVin) {
        var command = new CreateIssueCommand(firstStudentBusVin, IssueType.FUEL_EFFICIENCY);
        issueCommandService.handle(command);
    }
}

