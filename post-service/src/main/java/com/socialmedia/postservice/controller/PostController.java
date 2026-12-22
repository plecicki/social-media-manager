package com.socialmedia.postservice.controller;

import com.socialmedia.postservice.dto.CreatePostRequestDTO;
import com.socialmedia.postservice.dto.PostResponseDTO;
import com.socialmedia.postservice.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PostResponseDTO create(@Valid @RequestBody CreatePostRequestDTO request) {
        return postService.createPost(request);
    }

    @GetMapping("/{id}")
    public PostResponseDTO get(@PathVariable String id) {
        return postService.getPost(id);
    }
}
