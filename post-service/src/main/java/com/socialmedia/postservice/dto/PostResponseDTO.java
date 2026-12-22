package com.socialmedia.postservice.dto;

import java.time.Instant;

public record PostResponseDTO(
        String id,
        String authorId,
        String content,
        Instant createdAt
) {
}
