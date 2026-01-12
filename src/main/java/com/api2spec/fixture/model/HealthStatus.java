package com.api2spec.fixture.model;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record HealthStatus(String status, String version) {}
