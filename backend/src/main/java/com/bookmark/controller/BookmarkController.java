package com.bookmark.controller;

import com.bookmark.entity.Bookmark;
import com.bookmark.service.BookmarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookmarks")
public class BookmarkController {
    @Autowired
    private BookmarkService bookmarkService;

    @PostMapping
    public Bookmark create(@RequestBody Bookmark bookmark) {
        return bookmarkService.create(bookmark);
    }

    @GetMapping("/user/{userId}")
    public List<Bookmark> findByUserId(@PathVariable Long userId) {
        return bookmarkService.findByUserId(userId);
    }

    @GetMapping("/user/{userId}/category/{categoryId}")
    public List<Bookmark> findByUserIdAndCategoryId(@PathVariable Long userId, @PathVariable Long categoryId) {
        return bookmarkService.findByUserIdAndCategoryId(userId, categoryId);
    }

    @GetMapping("/user/{userId}/public")
    public List<Bookmark> findByUserIdAndIsPublicTrue(@PathVariable Long userId) {
        return bookmarkService.findByUserIdAndIsPublicTrue(userId);
    }

    @GetMapping("/user/{userId}/starred")
    public List<Bookmark> findByUserIdAndIsStarredTrue(@PathVariable Long userId) {
        return bookmarkService.findByUserIdAndIsStarredTrue(userId);
    }

    @GetMapping("/user/{userId}/pinned")
    public List<Bookmark> findByUserIdAndIsPinnedTrue(@PathVariable Long userId) {
        return bookmarkService.findByUserIdAndIsPinnedTrue(userId);
    }

    @GetMapping("/user/{userId}/read-later")
    public List<Bookmark> findByUserIdAndIsReadLaterTrue(@PathVariable Long userId) {
        return bookmarkService.findByUserIdAndIsReadLaterTrue(userId);
    }

    @GetMapping("/user/{userId}/search")
    public List<Bookmark> search(@PathVariable Long userId, @RequestParam String keyword) {
        return bookmarkService.search(userId, keyword);
    }

    @PutMapping("/{id}")
    public Bookmark update(@PathVariable Long id, @RequestBody Bookmark bookmark) {
        bookmark.setId(id);
        return bookmarkService.update(bookmark);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bookmarkService.delete(id);
    }

    @GetMapping("/{id}")
    public Bookmark findById(@PathVariable Long id) {
        return bookmarkService.findById(id);
    }

    @PostMapping("/import")
    public List<Bookmark> importBookmarks(@RequestBody List<Bookmark> bookmarks) {
        return bookmarkService.importBookmarks(bookmarks);
    }
}
