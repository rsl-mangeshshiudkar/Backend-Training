package com.example.GraphQL.Controller;

import com.example.GraphQL.Service.LikeService;
import com.example.GraphQL.Service.PostService;
import com.example.GraphQL.model.Post;
import com.example.GraphQL.model.PostLike;
import com.example.GraphQL.model.User;
import com.example.GraphQL.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final LikeService likeService;
    private final UserRepository userRepository;

    @QueryMapping
    @PreAuthorize("isAuthenticated()")
    public Post getPost(@Argument Long id) {
        return postService.getPost(id);
    }

    @QueryMapping
    @PreAuthorize("isAuthenticated()")
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }

    @MutationMapping
    @PreAuthorize("isAuthenticated()")
    public Post createPost(@Argument String content) {
        return postService.createPost(content);
    }

    @SchemaMapping(typeName = "Post")
    public List<PostLike> likes(Post post) {
        return likeService.getLikes(post.getId());
    }

    @SchemaMapping(typeName = "Post")
    public int likeCount(Post post) {
        return (int) likeService.getLikeCount(post.getId());
    }

    @QueryMapping
    @PreAuthorize("isAuthenticated()")
    public User getUser(@Argument Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
