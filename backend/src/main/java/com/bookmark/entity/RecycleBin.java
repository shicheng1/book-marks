package com.bookmark.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "recycle_bin")
public class RecycleBin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bookmark_id", nullable = false)
    private Long bookmarkId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "deleted_at", updatable = false)
    private LocalDateTime deletedAt;

    @PrePersist
    public void prePersist() {
        deletedAt = LocalDateTime.now();
    }
}
