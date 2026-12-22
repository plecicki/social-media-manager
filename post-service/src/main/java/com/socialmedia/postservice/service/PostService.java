package com.socialmedia.postservice.service;

import com.socialmedia.postservice.dto.CreatePostRequestDTO;
import com.socialmedia.postservice.dto.PostResponseDTO;
import com.socialmedia.postservice.exception.PostNotFoundException;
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

    @Transactional
    public PostResponseDTO createPost(CreatePostRequestDTO request) {
        Post post = new Post(
                UUID.randomUUID().toString(),
                request.authorId(),
                request.content(),
                Instant.now()
        );

        Post saved = postRepository.save(post);

        // TODO (krok 3): opublikuj PostCreatedEvent do Kafki (temat "posts", klucz = authorId).
        // Wstrzykniemy tu PostEventPublisher i wywołamy publish(...) PO zapisie do bazy.

        return postMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public PostResponseDTO getPost(String id) {
        return postRepository.findById(id)
                .map(postMapper::toDto)
                .orElseThrow(() -> new PostNotFoundException(id));
    }
}
