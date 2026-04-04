package com.bookmark.controller;

import com.bookmark.entity.Bookmark;
import com.bookmark.entity.RecycleBin;
import com.bookmark.service.RecycleBinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recycle-bin")
public class RecycleBinController {
    @Autowired
    private RecycleBinService recycleBinService;

    @GetMapping("/user/{userId}")
    public List<RecycleBin> findByUserId(@PathVariable Long userId) {
        return recycleBinService.findByUserId(userId);
    }

    @PostMapping("/restore/{id}")
    public Bookmark restore(@PathVariable Long id) {
        return recycleBinService.restore(id);
    }

    @DeleteMapping("/permanent/{id}")
    public void permanentDelete(@PathVariable Long id) {
        recycleBinService.permanentDelete(id);
    }

    @DeleteMapping("/empty/{userId}")
    public void emptyRecycleBin(@PathVariable Long userId) {
        recycleBinService.emptyRecycleBin(userId);
    }
}
