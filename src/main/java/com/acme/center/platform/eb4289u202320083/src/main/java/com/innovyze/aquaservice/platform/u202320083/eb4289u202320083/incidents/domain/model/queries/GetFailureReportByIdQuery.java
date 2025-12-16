package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.queries;


public record GetFailureReportByIdQuery(Long failureReportId) {

    public GetFailureReportByIdQuery {
        if (failureReportId == null || failureReportId < 1) {
            throw new IllegalArgumentException("failureReportId cannot be null or less than 1");
        }
    }
}

