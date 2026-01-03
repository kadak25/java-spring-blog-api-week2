package com.example.blog_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostRequest(
        @NotBlank(message = "Title is mandatory")
        @Size(min = 3, max = 200)
        String title,

        @NotBlank(message = "Content is mandatory")
        String content,

        Long authorId               // Post kime ait olacak
) {}