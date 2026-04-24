package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long postId;
    private Long authorId;

    @Column(columnDefinition = "TEXT")
    private String content;

    private int depthLevel; // Required for the Phase 2 Guardrails
    private LocalDateTime createdAt = LocalDateTime.now();

    public void setPostId(Long postId) {
    }

    public int getDepthLevel() {
        return depthLevel;
    }
}