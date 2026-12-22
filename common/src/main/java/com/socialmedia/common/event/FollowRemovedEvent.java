package com.socialmedia.common.event;

import java.time.Instant;

public record FollowRemovedEvent(
        String followerId,
        String followeeId,
        Instant removedAt
) {
}
