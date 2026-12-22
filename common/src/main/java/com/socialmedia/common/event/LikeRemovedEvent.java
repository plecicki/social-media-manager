package com.socialmedia.common.event;

import java.time.Instant;

public record LikeRemovedEvent(
        String likeId,
        String postId,
        String userId,
        Instant removedAt
) {
}
