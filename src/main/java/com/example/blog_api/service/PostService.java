package com.example.blog_api.service;
import com.example.blog_api.entity.Comment;

import com.example.blog_api.dto.CommentRequest;
import com.example.blog_api.dto.CommentResponse;
import com.example.blog_api.dto.PostRequest;
import com.example.blog_api.dto.PostResponse;
import com.example.blog_api.entity.Post;
import com.example.blog_api.entity.User;
import com.example.blog_api.repository.PostRepository;
import com.example.blog_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    // Tüm postları sayfalı ve sıralı getir
    public Page<PostResponse> getAllPosts(Pageable pageable) {
        return postRepository.findAll(pageable)
                .map(this::mapToPostResponse);
    }

    // Tek post + yorumlarını getir
    public PostResponse getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
        return mapToPostResponse(post);
    }

    // Yeni post oluştur
    @Transactional
    public PostResponse createPost(PostRequest request) {
        User author = userRepository.findById(request.authorId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.authorId()));

        Post post = Post.builder()
                .title(request.title())
                .content(request.content())
                .author(author)
                .build();

        Post saved = postRepository.save(post);
        return mapToPostResponse(saved);
    }

    private PostResponse mapToPostResponse(Post post) {
        List<CommentResponse> commentResponses = post.getComments().stream()
                .map(comment -> new CommentResponse(
                        comment.getId(),
                        comment.getText(),
                        comment.getCreatedAt(),
                        comment.getAuthor().getName()
                ))
                .toList();

        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getCreatedAt(),
                post.getAuthor().getName(),
                post.getAuthor().getEmail(),
                commentResponses
        );
    }
    // Yeni yorum ekle
    @Transactional
    public PostResponse addComment(Long postId, CommentRequest request) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + postId));

        User author = userRepository.findById(request.authorId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.authorId()));

        Comment comment = Comment.builder()
                .text(request.text())
                .post(post)
                .author(author)
                .build();

        post.getComments().add(comment);  // İlişkiyi kur
        Post savedPost = postRepository.save(post);

        return mapToPostResponse(savedPost);
    }
}