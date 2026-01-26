package com.api2spec.fixture.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Put;
import io.micronaut.http.annotation.QueryValue;
import io.micronaut.core.annotation.Nullable;
import java.util.List;

@Controller("/posts")
public class PostController {

    @Get
    public List<com.api2spec.fixture.model.Post> list(@Nullable @QueryValue Integer limit, @Nullable @QueryValue Integer offset) {
        return List.of(
            new com.api2spec.fixture.model.Post(1, 1, "First Post", "Hello world"),
            new com.api2spec.fixture.model.Post(2, 1, "Second Post", "Another post")
        );
    }

    @Get("/{id}")
    public com.api2spec.fixture.model.Post get(int id) {
        return new com.api2spec.fixture.model.Post(id, 1, "Sample Post", "Post body");
    }

    @Post
    public HttpResponse<com.api2spec.fixture.model.Post> create(@Body com.api2spec.fixture.model.Post post) {
        return HttpResponse.created(new com.api2spec.fixture.model.Post(1, post.userId(), post.title(), post.body()));
    }

    @Put("/{id}")
    public com.api2spec.fixture.model.Post update(int id, @Body com.api2spec.fixture.model.Post post) {
        return new com.api2spec.fixture.model.Post(id, post.userId(), post.title(), post.body());
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(int id) {
        return HttpResponse.noContent();
    }
}
