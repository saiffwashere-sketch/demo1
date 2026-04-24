package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class SocialController {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private StringRedisTemplate redisTemplate; // Phase 2: Redis Connection

    // POST /api/posts - Create a new post (Phase 1)
    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postRepository.save(post);
    }

    // POST /api/posts/{postId}/comments - Add a comment (Phase 1 + 2)
    @PostMapping("/{postId}/comments")
    public Comment addComment(@PathVariable Long postId, @RequestBody Comment comment) {
        // PHASE 2 GUARDRAIL: Block if conversation depth > 20
        if (comment.getDepthLevel() > 20) {
            throw new RuntimeException("Bot activity detected! Comment depth limit reached.");
        }
        comment.setPostId(postId);
        return commentRepository.save(comment);
    }

    // POST /api/posts/{postId}/like - Like a post (Phase 2 Redis)
    @PostMapping("/{postId}/like")
    public String likePost(@PathVariable Long postId) {
        // PHASE 2 VIRALITY: Increment likes in Redis instantly
        Long likes = redisTemplate.opsForValue().increment("post:" + postId + ":likes");
        return "Post " + postId + " now has " + likes + " likes in Redis!";
    }
}