package com.api2spec.fixture.controller;

import com.api2spec.fixture.model.Post;
import com.api2spec.fixture.model.User;
import io.micronaut.core.type.Argument;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.http.client.exceptions.HttpClientResponseException;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@MicronautTest
class UserControllerTest {

    @Inject
    @Client("/")
    HttpClient client;

    @Test
    void listUsers_returnsUserList() {
        var response = client.toBlocking().exchange(
            HttpRequest.GET("/users"),
            Argument.listOf(User.class)
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        List<User> users = response.body();
        assertNotNull(users);
        assertEquals(2, users.size());
        assertEquals("Alice", users.get(0).name());
        assertEquals("alice@example.com", users.get(0).email());
        assertEquals("Bob", users.get(1).name());
    }

    @Test
    void getUser_returnsUser() {
        var response = client.toBlocking().exchange(
            HttpRequest.GET("/users/42"),
            User.class
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        User user = response.body();
        assertNotNull(user);
        assertEquals(42, user.id());
        assertEquals("Sample User", user.name());
        assertEquals("user@example.com", user.email());
    }

    @Test
    void createUser_returnsCreatedUser() {
        User newUser = new User(0, "Charlie", "charlie@example.com");

        var response = client.toBlocking().exchange(
            HttpRequest.POST("/users", newUser),
            User.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatus());

        User created = response.body();
        assertNotNull(created);
        assertEquals(1, created.id());
        assertEquals("Charlie", created.name());
        assertEquals("charlie@example.com", created.email());
    }

    @Test
    void createUser_withEmptyBody_returnsBadRequest() {
        var exception = assertThrows(HttpClientResponseException.class, () ->
            client.toBlocking().exchange(
                HttpRequest.POST("/users", ""),
                User.class
            )
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
    }

    @Test
    void createUser_withInvalidJson_returnsBadRequest() {
        var exception = assertThrows(HttpClientResponseException.class, () ->
            client.toBlocking().exchange(
                HttpRequest.POST("/users", "{invalid json}")
                    .contentType("application/json"),
                User.class
            )
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
    }

    @Test
    void updateUser_returnsUpdatedUser() {
        User updatedUser = new User(0, "Updated Name", "updated@example.com");

        var response = client.toBlocking().exchange(
            HttpRequest.PUT("/users/123", updatedUser),
            User.class
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        User user = response.body();
        assertNotNull(user);
        assertEquals(123, user.id());
        assertEquals("Updated Name", user.name());
        assertEquals("updated@example.com", user.email());
    }

    @Test
    void deleteUser_returnsNoContent() {
        var response = client.toBlocking().exchange(
            HttpRequest.DELETE("/users/456")
        );

        assertEquals(HttpStatus.NO_CONTENT, response.getStatus());
    }

    @Test
    void getUserPosts_returnsPostList() {
        var response = client.toBlocking().exchange(
            HttpRequest.GET("/users/1/posts"),
            Argument.listOf(Post.class)
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        List<Post> posts = response.body();
        assertNotNull(posts);
        assertEquals(1, posts.size());
        assertEquals(1, posts.get(0).userId());
        assertEquals("User Post", posts.get(0).title());
    }
}
