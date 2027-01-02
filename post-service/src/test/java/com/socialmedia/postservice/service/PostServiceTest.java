package com.socialmedia.postservice.service;

import com.socialmedia.common.event.PostCreatedEvent;
import com.socialmedia.postservice.dto.CreatePostRequestDTO;
import com.socialmedia.postservice.dto.PostResponseDTO;
import com.socialmedia.postservice.exception.PostNotFoundException;
import com.socialmedia.postservice.kafka.PostEventPublisher;
import com.socialmedia.postservice.mapper.PostMapper;
import com.socialmedia.postservice.model.Post;
import com.socialmedia.postservice.repository.PostRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private PostMapper postMapper;

    @Mock
    private PostEventPublisher postEventPublisher;

    @InjectMocks
    private PostService postService;

    @Test
    void createPostSavesPublishesAndReturnsDto() {
        CreatePostRequestDTO request = new CreatePostRequestDTO("alice", "hello");
        Post saved = new Post("p1", "alice", "hello", Instant.now());
        PostResponseDTO dto = new PostResponseDTO("p1", "alice", "hello", saved.getCreatedAt());

        when(postRepository.save(any(Post.class))).thenReturn(saved);
        when(postMapper.toDto(saved)).thenReturn(dto);

        PostResponseDTO result = postService.createPost(request);

        verify(postRepository).save(any(Post.class));
        verify(postEventPublisher).publish(any(PostCreatedEvent.class));
        assertThat(result.id()).isEqualTo("p1");
        assertThat(result.authorId()).isEqualTo("alice");
    }

    @Test
    void getPostReturnsDtoWhenFound() {
        Post post = new Post("p1", "alice", "hello", Instant.now());
        PostResponseDTO dto = new PostResponseDTO("p1", "alice", "hello", post.getCreatedAt());

        when(postRepository.findById("p1")).thenReturn(Optional.of(post));
        when(postMapper.toDto(post)).thenReturn(dto);

        assertThat(postService.getPost("p1").content()).isEqualTo("hello");
    }

    @Test
    void getPostThrowsWhenNotFound() {
        when(postRepository.findById("nope")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> postService.getPost("nope"))
                .isInstanceOf(PostNotFoundException.class);
    }
}
