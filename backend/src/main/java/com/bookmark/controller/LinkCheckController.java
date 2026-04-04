package com.bookmark.controller;

import com.bookmark.service.LinkCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/link-check")
public class LinkCheckController {
    @Autowired
    private LinkCheckService linkCheckService;

    @GetMapping("/user/{userId}")
    public Map<Long, Boolean> checkLinks(@PathVariable Long userId) {
        return linkCheckService.checkLinks(userId);
    }

    @GetMapping("/bookmark/{bookmarkId}")
    public boolean checkBookmark(@PathVariable Long bookmarkId) {
        return linkCheckService.checkBookmark(bookmarkId);
    }
}
