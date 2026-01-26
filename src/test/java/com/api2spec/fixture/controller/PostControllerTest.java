package com.api2spec.fixture.controller;

import com.api2spec.fixture.model.Post;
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
class PostControllerTest {

    @Inject
    @Client("/")
    HttpClient client;

    @Test
    void listPosts_returnsPostList() {
        var response = client.toBlocking().exchange(
            HttpRequest.GET("/posts"),
            Argument.listOf(Post.class)
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        List<Post> posts = response.body();
        assertNotNull(posts);
        assertEquals(2, posts.size());
        assertEquals("First Post", posts.get(0).title());
        assertEquals("Hello world", posts.get(0).body());
        assertEquals("Second Post", posts.get(1).title());
    }

    @Test
    void listPosts_withQueryParams_returnsPostList() {
        var response = client.toBlocking().exchange(
            HttpRequest.GET("/posts?limit=10&offset=0"),
            Argument.listOf(Post.class)
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        List<Post> posts = response.body();
        assertNotNull(posts);
        assertFalse(posts.isEmpty());
    }

    @Test
    void getPost_returnsPost() {
        var response = client.toBlocking().exchange(
            HttpRequest.GET("/posts/99"),
            Post.class
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        Post post = response.body();
        assertNotNull(post);
        assertEquals(99, post.id());
        assertEquals(1, post.userId());
        assertEquals("Sample Post", post.title());
        assertEquals("Post body", post.body());
    }

    @Test
    void createPost_returnsCreatedPost() {
        Post newPost = new Post(0, 5, "New Post Title", "New post content");

        var response = client.toBlocking().exchange(
            HttpRequest.POST("/posts", newPost),
            Post.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatus());

        Post created = response.body();
        assertNotNull(created);
        assertEquals(1, created.id());
        assertEquals(5, created.userId());
        assertEquals("New Post Title", created.title());
        assertEquals("New post content", created.body());
    }

    @Test
    void createPost_withEmptyBody_returnsBadRequest() {
        var exception = assertThrows(HttpClientResponseException.class, () ->
            client.toBlocking().exchange(
                HttpRequest.POST("/posts", ""),
                Post.class
            )
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
    }

    @Test
    void createPost_withInvalidJson_returnsBadRequest() {
        var exception = assertThrows(HttpClientResponseException.class, () ->
            client.toBlocking().exchange(
                HttpRequest.POST("/posts", "{not valid json}")
                    .contentType("application/json"),
                Post.class
            )
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
    }

    @Test
    void getNonExistentEndpoint_returnsNotFound() {
        var exception = assertThrows(HttpClientResponseException.class, () ->
            client.toBlocking().exchange(
                HttpRequest.GET("/posts/nonexistent/path"),
                Post.class
            )
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
    }

    @Test
    void updatePost_returnsUpdatedPost() {
        Post updatedPost = new Post(0, 3, "Updated Title", "Updated content");

        var response = client.toBlocking().exchange(
            HttpRequest.PUT("/posts/123", updatedPost),
            Post.class
        );

        assertEquals(HttpStatus.OK, response.getStatus());

        Post post = response.body();
        assertNotNull(post);
        assertEquals(123, post.id());
        assertEquals(3, post.userId());
        assertEquals("Updated Title", post.title());
        assertEquals("Updated content", post.body());
    }

    @Test
    void deletePost_returnsNoContent() {
        var response = client.toBlocking().exchange(
            HttpRequest.DELETE("/posts/456")
        );

        assertEquals(HttpStatus.NO_CONTENT, response.getStatus());
    }
}
