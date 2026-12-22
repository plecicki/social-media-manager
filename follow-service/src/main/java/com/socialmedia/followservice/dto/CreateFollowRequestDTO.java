package com.socialmedia.followservice.dto;

public record CreateFollowRequestDTO(
        String followerId,
        String followeeId
) {
}
