package com.socialmedia.common.event;

import java.time.Instant;

/**
 * Fakt: użytkownik przestał obserwować innego użytkownika.
 * Publikowany na temat "follows", klucz = followeeId.
 */
public record FollowRemovedEvent(
        String followerId,
        String followeeId,
        Instant removedAt
) {
}
