package com.example.GraphQL.Repository;

import com.example.GraphQL.model.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LikeRepository extends JpaRepository<PostLike, Long> {

    boolean existsByUserIdAndPostId(Long userId, Long postId);

    long countByPostId(Long postId);

    List<PostLike> findByPostId(Long postId);

    void deleteByUserIdAndPostId(Long userId, Long postId);
}