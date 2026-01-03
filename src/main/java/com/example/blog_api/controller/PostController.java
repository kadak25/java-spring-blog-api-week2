package com.example.blog_api.controller;

import com.example.blog_api.dto.CommentRequest;
import com.example.blog_api.dto.PostRequest;
import com.example.blog_api.dto.PostResponse;
import com.example.blog_api.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    // Tüm postları sayfalı getir
    @GetMapping
    public ResponseEntity<Page<PostResponse>> getAllPosts(
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {
        return ResponseEntity.ok(postService.getAllPosts(pageable));
    }

    // Tek post + yorumlarını getir
    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getPostById(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    // Yeni post oluştur
    @PostMapping
    public ResponseEntity<PostResponse> createPost(@Valid @RequestBody PostRequest request) {
        PostResponse created = postService.createPost(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // Yorum ekle
    @PostMapping("/{postId}/comments")
    public ResponseEntity<PostResponse> addComment(
            @PathVariable Long postId,
            @Valid @RequestBody CommentRequest request) {
        PostResponse updatedPost = postService.addComment(postId, request);
        return ResponseEntity.ok(updatedPost);
    }
}