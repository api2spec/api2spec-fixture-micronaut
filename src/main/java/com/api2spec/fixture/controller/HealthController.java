package com.api2spec.fixture.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import com.api2spec.fixture.model.HealthStatus;

@Controller("/health")
public class HealthController {

    @Get
    public HealthStatus health() {
        return new HealthStatus("ok", "0.1.0");
    }

    @Get("/ready")
    public HealthStatus ready() {
        return new HealthStatus("ready", "0.1.0");
    }
}
