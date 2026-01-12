package com.api2spec.fixture.model;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record User(int id, String name, String email) {}
