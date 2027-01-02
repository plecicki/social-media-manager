package com.socialmedia.postservice.mapper;

import com.socialmedia.postservice.dto.PostResponseDTO;
import com.socialmedia.postservice.model.Post;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

class PostMapperTest {

    private final PostMapper mapper = Mappers.getMapper(PostMapper.class);

    @Test
    void mapsAllFields() {
        Instant createdAt = Instant.now();
        Post post = new Post("p1", "alice", "hello", createdAt);

        PostResponseDTO dto = mapper.toDto(post);

        assertThat(dto.id()).isEqualTo("p1");
        assertThat(dto.authorId()).isEqualTo("alice");
        assertThat(dto.content()).isEqualTo("hello");
        assertThat(dto.createdAt()).isEqualTo(createdAt);
    }

    @Test
    void mapsNullToNull() {
        assertThat(mapper.toDto(null)).isNull();
    }
}
