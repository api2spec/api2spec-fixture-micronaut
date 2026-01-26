package com.api2spec.fixture.controller;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@MicronautTest
class HealthControllerTest {

    @Inject
    @Client("/")
    HttpClient client;

    @Test
    void getHealth_returnsOkStatus() {
        var response = client.toBlocking().exchange(
            HttpRequest.GET("/health"),
            Map.class
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        var body = response.body();
        assertNotNull(body);
        assertEquals("ok", body.get("status"));
        assertEquals("0.1.0", body.get("version"));
    }

    @Test
    void getHealthReady_returnsReadyStatus() {
        var response = client.toBlocking().exchange(
            HttpRequest.GET("/health/ready"),
            Map.class
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        var body = response.body();
        assertNotNull(body);
        assertEquals("ready", body.get("status"));
        assertEquals("0.1.0", body.get("version"));
    }
}
