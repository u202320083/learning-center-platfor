package com.casoprofe.casoprofe.shared.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

import java.util.UUID;


@Embeddable
public record AssetCode(String assetCode) {

    public AssetCode() {
        this(null);
    }


    public AssetCode {
        if (assetCode == null || assetCode.isBlank()) {
            throw new IllegalArgumentException("asset Code cannot be null or blank");
        }
        try {
            UUID.fromString(assetCode);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("assetCode must be a valid UUID", e);
        }
    }
}

