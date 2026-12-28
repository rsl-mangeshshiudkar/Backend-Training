package com.example.GraphQL.Service;

import com.example.GraphQL.Repository.LikeRepository;
import com.example.GraphQL.Repository.PostRepository;
import com.example.GraphQL.Repository.UserRepository;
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
    private final UserRepository userRepository;

    @Transactional
    @CacheEvict(cacheNames = {"likeCounts", "postLikes"}, key = "#postId")
    public String likePost(Long userId, Long postId) {

        if (likeRepository.existsByUserIdAndPostId(
                userId, postId)) {
            return "Already liked";
        }

        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));

        PostLike like = new PostLike();
        like.setUser(user);
        like.setPost(post);

        likeRepository.save(like);

        return "Post liked successfully";
    }

    @Transactional
    @CacheEvict(cacheNames = {"likeCounts", "postLikes"}, key = "#postId")
    public String unlikePost(Long userId, Long postId) {

        likeRepository.deleteByUserIdAndPostId(userId, postId);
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