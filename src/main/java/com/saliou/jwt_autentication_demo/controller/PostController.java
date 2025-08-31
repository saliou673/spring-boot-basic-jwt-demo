package com.saliou.jwt_autentication_demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PostController {
    @GetMapping("/posts")
    @ResponseStatus(HttpStatus.OK)
    public List<Post> getUser() {
        return List.of(new Post("How to setup JWT token authentication", "Post content"));
    }

    public static record Post (String title, String content) {}
}

