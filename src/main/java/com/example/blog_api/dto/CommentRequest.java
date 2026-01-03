package com.example.blog_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CommentRequest(
        @NotBlank(message = "Comment text is mandatory")
        @Size(min = 2, max = 1000, message = "Comment must be between 2 and 1000 characters")
        String text,

        Long authorId               // Yorumu kim yazıyor
) {}