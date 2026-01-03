package com.example.blog_api.repository;

import com.example.blog_api.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Pagination ve sorting için hazır metod
    Page<Post> findAll(Pageable pageable);

    // Kullanıcının postlarını getir
    Page<Post> findByAuthorId(Long authorId, Pageable pageable);

    // Custom query
    // @Query("SELECT p FROM Post p WHERE p.title LIKE %:keyword%")
    // Page<Post> searchByTitleContaining(String keyword, Pageable pageable);
}