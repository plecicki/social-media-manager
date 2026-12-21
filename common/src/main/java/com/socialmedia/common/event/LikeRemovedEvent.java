package com.socialmedia.common.event;

import java.time.Instant;

/**
 * Fakt: użytkownik cofnął polubienie.
 * Publikowany na temat "likes", klucz = postId.
 */
public record LikeRemovedEvent(
        String likeId,
        String postId,
        String userId,
        Instant removedAt
) {
}
