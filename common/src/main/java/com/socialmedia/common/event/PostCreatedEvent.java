package com.socialmedia.common.event;

import java.time.Instant;

/**
 * Fakt: użytkownik opublikował post.
 * Publikowany na temat "posts", klucz = authorId.
 */
public record PostCreatedEvent(
        String postId,
        String authorId,
        String content,
        Instant createdAt
) {
}
