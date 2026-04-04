package com.bookmark.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "bookmark")
public class Bookmark {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "category_id")
    private Long categoryId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String url;

    private String description;

    @Column(name = "cover_image")
    private String coverImage;

    @Column(name = "is_public")
    private Boolean isPublic = false;

    @Column(name = "is_starred")
    private Boolean isStarred = false;

    @Column(name = "is_pinned")
    private Boolean isPinned = false;

    @Column(name = "visit_count")
    private Integer visitCount = 0;

    @Column(name = "last_visited_at")
    private LocalDateTime lastVisitedAt;

    @Column(name = "reading_progress")
    private Integer readingProgress = 0;

    @Column(name = "is_read_later")
    private Boolean isReadLater = false;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
