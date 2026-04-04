package com.bookmark.entity;

import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity
@Table(name = "bookmark_tag")
public class BookmarkTag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bookmark_id", nullable = false)
    private Long bookmarkId;

    @Column(name = "tag_id", nullable = false)
    private Long tagId;
}
