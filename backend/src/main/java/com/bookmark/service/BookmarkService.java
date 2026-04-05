package com.bookmark.service;

import com.bookmark.entity.Bookmark;
import com.bookmark.repository.BookmarkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookmarkService {
    @Autowired
    private BookmarkRepository bookmarkRepository;

    public Bookmark create(Bookmark bookmark) {
        return bookmarkRepository.save(bookmark);
    }

    public List<Bookmark> findByUserId(Long userId) {
        return bookmarkRepository.findByUserId(userId);
    }

    public List<Bookmark> findByUserIdAndCategoryId(Long userId, Long categoryId) {
        return bookmarkRepository.findByUserIdAndCategoryId(userId, categoryId);
    }

    public List<Bookmark> findByUserIdAndIsPublicTrue(Long userId) {
        return bookmarkRepository.findByUserIdAndIsPublicTrue(userId);
    }

    public List<Bookmark> findByUserIdAndIsStarredTrue(Long userId) {
        return bookmarkRepository.findByUserIdAndIsStarredTrue(userId);
    }

    public List<Bookmark> findByUserIdAndIsPinnedTrue(Long userId) {
        return bookmarkRepository.findByUserIdAndIsPinnedTrue(userId);
    }

    public List<Bookmark> findByUserIdAndIsReadLaterTrue(Long userId) {
        return bookmarkRepository.findByUserIdAndIsReadLaterTrue(userId);
    }

    public List<Bookmark> search(Long userId, String keyword) {
        return bookmarkRepository.findByUserIdAndTitleContainingOrUrlContainingOrDescriptionContaining(
                userId, keyword, keyword, keyword);
    }

    public Bookmark update(Bookmark bookmark) {
        return bookmarkRepository.save(bookmark);
    }

    public void delete(Long id) {
        bookmarkRepository.deleteById(id);
    }

    public Bookmark findById(Long id) {
        return bookmarkRepository.findById(id).orElse(null);
    }

    public void incrementVisitCount(Long id) {
        Bookmark bookmark = findById(id);
        if (bookmark != null) {
            bookmark.setVisitCount(bookmark.getVisitCount() + 1);
            bookmarkRepository.save(bookmark);
        }
    }

    public List<Bookmark> importBookmarks(List<Bookmark> bookmarks) {
        return bookmarkRepository.saveAll(bookmarks);
    }
}
