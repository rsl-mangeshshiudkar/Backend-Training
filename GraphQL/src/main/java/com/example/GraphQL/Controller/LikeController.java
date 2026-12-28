package com.example.GraphQL.Controller;

import com.example.GraphQL.Service.LikeService;
import com.example.GraphQL.model.Post;
import com.example.GraphQL.model.PostLike;
import com.example.GraphQL.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class LikeController {

    private final LikeService likeService;

    @MutationMapping
    @PreAuthorize("isAuthenticated()")
    public String likePost(@Argument Long userId, @Argument Long postId) {
        return likeService.likePost(userId, postId);
    }

    @MutationMapping
    @PreAuthorize("isAuthenticated()")
    public String unlikePost(@Argument Long userId, @Argument Long postId) {
        return likeService.unlikePost(userId, postId);
    }

    @SchemaMapping(typeName = "PostLike")
    public User user(PostLike postLike) {
        return postLike.getUser();
    }

    @SchemaMapping(typeName = "PostLike")
    public Post post(PostLike postLike) {
        return postLike.getPost();
    }
}
