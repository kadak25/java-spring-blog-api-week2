package com.example.blog_api.dto;

import java.time.LocalDateTime;
import java.util.List;

public record PostResponse(
        Long id,
        String title,
        String content,
        LocalDateTime createdAt,
        String authorName,
        String authorEmail,
        List<CommentResponse> comments
) {
    public PostResponse {
        if (comments == null) {
            comments = List.of();
        }
    }
}