package com.example.GraphQL.Repository;

import com.example.GraphQL.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
