package com.bookmark.controller;

import com.bookmark.entity.Bookmark;
import com.bookmark.entity.Share;
import com.bookmark.service.ShareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shares")
public class ShareController {
    @Autowired
    private ShareService shareService;

    @PostMapping
    public Share create(@RequestBody Share share) {
        return shareService.createShare(share.getBookmarkId(), share.getUserId());
    }

    @GetMapping("/user/{userId}")
    public List<Share> findByUserId(@PathVariable Long userId) {
        return shareService.findByUserId(userId);
    }

    @GetMapping("/{shareCode}")
    public Bookmark getSharedBookmark(@PathVariable String shareCode) {
        return shareService.getSharedBookmark(shareCode);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        shareService.delete(id);
    }
}
