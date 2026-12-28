package com.example.GraphQL.Service;

import com.example.GraphQL.Repository.PostRepository;
import com.example.GraphQL.Security.CurrentUserService;
import com.example.GraphQL.model.Post;
import com.example.GraphQL.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final CurrentUserService currentUserService;

    @Cacheable(cacheNames = "posts", key = "#id")
    public Post getPost(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Post not found"));
    }

    @Cacheable(cacheNames = "allPosts", key = "'all'")
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @CacheEvict(cacheNames = "allPosts", key = "'all'")
    public Post createPost(String content, Long authorId) {

        User author = currentUserService.getCurrentUser();

        Post post = new Post();
        post.setContent(content);
        post.setAuthor(author);

        return postRepository.save(post);
    }
}