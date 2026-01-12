package com.api2spec.fixture.model;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record Post(int id, int userId, String title, String body) {}
