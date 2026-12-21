package com.socialmedia.common.event;

import java.time.Instant;

/**
 * Fakt: użytkownik zaczął obserwować innego użytkownika.
 * Publikowany na temat "follows", klucz = followeeId (osoba obserwowana).
 */
public record FollowCreatedEvent(
        String followerId,
        String followeeId,
        Instant createdAt
) {
}
