package com.socialmedia.postservice.service;

import com.socialmedia.common.event.PostCreatedEvent;
import com.socialmedia.postservice.dto.CreatePostRequestDTO;
import com.socialmedia.postservice.dto.PostResponseDTO;
import com.socialmedia.postservice.exception.PostNotFoundException;
import com.socialmedia.postservice.kafka.PostEventPublisher;
import com.socialmedia.postservice.mapper.PostMapper;
import com.socialmedia.postservice.model.Post;
import com.socialmedia.postservice.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;
    private final PostEventPublisher postEventPublisher;

    @Transactional
    public PostResponseDTO createPost(CreatePostRequestDTO request) {
        Post post = new Post(
                UUID.randomUUID().toString(),
                request.authorId(),
                request.content(),
                Instant.now()
        );

        Post saved = postRepository.save(post);

        PostCreatedEvent event = new PostCreatedEvent(
                saved.getId(),
                saved.getAuthorId(),
                saved.getContent(),
                saved.getCreatedAt()
        );
        postEventPublisher.publish(event);

        return postMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public PostResponseDTO getPost(String id) {
        return postRepository.findById(id)
                .map(postMapper::toDto)
                .orElseThrow(() -> new PostNotFoundException(id));
    }
}
