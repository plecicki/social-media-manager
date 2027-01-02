package com.socialmedia.postservice.controller;

import com.socialmedia.common.logging.CorrelationIdAutoConfiguration;
import com.socialmedia.postservice.dto.PostResponseDTO;
import com.socialmedia.postservice.exception.PostNotFoundException;
import com.socialmedia.postservice.service.PostService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PostController.class)
@ImportAutoConfiguration(CorrelationIdAutoConfiguration.class)
class PostControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PostService postService;

    @Test
    void createPostReturns201() throws Exception {
        PostResponseDTO dto = new PostResponseDTO("p1", "alice", "hello", Instant.now());
        when(postService.createPost(any())).thenReturn(dto);

        mockMvc.perform(post("/posts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"authorId\":\"alice\",\"content\":\"hello\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("p1"))
                .andExpect(jsonPath("$.authorId").value("alice"));
    }

    @Test
    void createPostWithBlankAuthorReturns400() throws Exception {
        mockMvc.perform(post("/posts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"authorId\":\"\",\"content\":\"hello\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getPostReturns200() throws Exception {
        PostResponseDTO dto = new PostResponseDTO("p1", "alice", "hello", Instant.now());
        when(postService.getPost("p1")).thenReturn(dto);

        mockMvc.perform(get("/posts/p1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value("hello"));
    }

    @Test
    void getPostReturns404WhenNotFound() throws Exception {
        when(postService.getPost("nope")).thenThrow(new PostNotFoundException("nope"));

        mockMvc.perform(get("/posts/nope"))
                .andExpect(status().isNotFound());
    }
}
