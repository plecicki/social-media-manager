package com.socialmedia.common.event;

import java.time.Instant;

public record PostCreatedEvent(
        String postId,
        String authorId,
        String content,
        Instant createdAt
) {
}
