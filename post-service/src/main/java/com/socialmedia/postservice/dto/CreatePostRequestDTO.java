package com.socialmedia.postservice.dto;

import jakarta.validation.constraints.NotBlank;

public record CreatePostRequestDTO(
        @NotBlank String authorId,
        @NotBlank String content
) {
}
