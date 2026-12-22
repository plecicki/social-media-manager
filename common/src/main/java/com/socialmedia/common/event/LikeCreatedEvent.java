package com.socialmedia.common.event;

import java.time.Instant;

public record LikeCreatedEvent(
        String likeId,
        String postId,
        String userId,
        Instant createdAt
) {
}
