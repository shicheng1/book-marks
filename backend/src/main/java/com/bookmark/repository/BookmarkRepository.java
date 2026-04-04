package com.bookmark.repository;

import com.bookmark.entity.Bookmark;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
    List<Bookmark> findByUserId(Long userId);
    List<Bookmark> findByUserIdAndCategoryId(Long userId, Long categoryId);
    List<Bookmark> findByUserIdAndIsPublicTrue(Long userId);
    List<Bookmark> findByUserIdAndIsStarredTrue(Long userId);
    List<Bookmark> findByUserIdAndIsPinnedTrue(Long userId);
    List<Bookmark> findByUserIdAndIsReadLaterTrue(Long userId);
    List<Bookmark> findByUserIdAndTitleContainingOrUrlContainingOrDescriptionContaining(
            Long userId, String title, String url, String description);
}
