package com.example.GraphQL.Service;

import com.example.GraphQL.Repository.LikeRepository;
import com.example.GraphQL.Repository.PostRepository;
import com.example.GraphQL.Security.CurrentUserService;
import com.example.GraphQL.model.Post;
import com.example.GraphQL.model.PostLike;
import com.example.GraphQL.model.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LikeService {

    private final LikeRepository likeRepository;
    private final PostRepository postRepository;
    private final CurrentUserService currentUserService;

    @Transactional
    @CacheEvict(cacheNames = {"likeCounts", "postLikes"}, key = "#postId")
    public String likePost(Long postId) {

        User user = currentUserService.getCurrentUser();

        if (likeRepository.existsByUserIdAndPostId(
                user.getId(), postId)) {
            return "Already liked";
        }

        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));

        PostLike like = new PostLike();
        like.setUser(user);
        like.setPost(post);

        likeRepository.save(like);

        return "Post liked successfully";
    }

    @Transactional
    @CacheEvict(cacheNames = {"likeCounts", "postLikes"}, key = "#postId")
    public String unlikePost(Long postId) {

        User user = currentUserService.getCurrentUser();

        likeRepository.deleteByUserIdAndPostId(user.getId(), postId);
        return "Post unliked successfully";
    }

    @Cacheable(cacheNames = "likeCounts", key = "#postId")
    public long getLikeCount(Long postId) {
        return likeRepository.countByPostId(postId);
    }

    @Cacheable(cacheNames = "postLikes", key = "#postId")
    public List<PostLike> getLikes(Long postId) {
        return likeRepository.findByPostId(postId);
    }
}