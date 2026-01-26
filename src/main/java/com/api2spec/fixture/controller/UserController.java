package com.api2spec.fixture.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Put;
import com.api2spec.fixture.model.User;
import java.util.List;

@Controller("/users")
public class UserController {

    @Get
    public List<User> list() {
        return List.of(
            new User(1, "Alice", "alice@example.com"),
            new User(2, "Bob", "bob@example.com")
        );
    }

    @Get("/{id}")
    public User get(int id) {
        return new User(id, "Sample User", "user@example.com");
    }

    @Post
    public HttpResponse<User> create(@Body User user) {
        return HttpResponse.created(new User(1, user.name(), user.email()));
    }

    @Put("/{id}")
    public User update(int id, @Body User user) {
        return new User(id, user.name(), user.email());
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(int id) {
        return HttpResponse.noContent();
    }

    @Get("/{userId}/posts")
    public List<com.api2spec.fixture.model.Post> userPosts(int userId) {
        return List.of(new com.api2spec.fixture.model.Post(1, userId, "User Post", "Content"));
    }
}
