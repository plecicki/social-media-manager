package com.socialmedia.common.event;

import java.time.Instant;

/**
 * Fakt: użytkownik polubił post.
 * Publikowany na temat "likes", klucz = postId.
 */
public record LikeCreatedEvent(
        String likeId,
        String postId,
        String userId,
        Instant createdAt
) {
}
