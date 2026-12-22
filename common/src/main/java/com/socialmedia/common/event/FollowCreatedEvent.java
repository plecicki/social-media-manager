package com.socialmedia.common.event;

import java.time.Instant;

public record FollowCreatedEvent(
        String followerId,
        String followeeId,
        Instant createdAt
) {
}
