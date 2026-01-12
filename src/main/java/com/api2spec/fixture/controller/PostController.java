package com.api2spec.fixture.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;
import io.micronaut.core.annotation.Nullable;
import com.api2spec.fixture.model.Post;
import java.util.List;

@Controller("/posts")
public class PostController {

    @Get
    public List<Post> list(@Nullable @QueryValue Integer limit, @Nullable @QueryValue Integer offset) {
        return List.of(
            new Post(1, 1, "First Post", "Hello world"),
            new Post(2, 1, "Second Post", "Another post")
        );
    }

    @Get("/{id}")
    public Post get(int id) {
        return new Post(id, 1, "Sample Post", "Post body");
    }

    @Post
    public HttpResponse<Post> create(@Body Post post) {
        return HttpResponse.created(new Post(1, post.userId(), post.title(), post.body()));
    }
}
