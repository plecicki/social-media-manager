package com.socialmedia.likeservice.dto;

public record CreateLikeRequestDTO(
        String postId,
        String userId
) {
}
