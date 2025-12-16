package com.innovyze.aquaservice.platform.u202320083.eb4289u202320083.incidents.domain.model.valueobjects;

public enum FailureReportState {

    PENDING(0),
    FLAGGED(1),
    ACCEPTED(2),
    EVALUATED(3),
    RESOLVED(4),
    CLOSED(5);

    private final int id;

    FailureReportState(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
