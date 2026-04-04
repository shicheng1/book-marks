package com.bookmark.service;

import com.bookmark.entity.Bookmark;
import com.bookmark.entity.RecycleBin;
import com.bookmark.repository.BookmarkRepository;
import com.bookmark.repository.RecycleBinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RecycleBinService {
    @Autowired
    private RecycleBinRepository recycleBinRepository;
    
    @Autowired
    private BookmarkRepository bookmarkRepository;

    public void moveToRecycleBin(Long bookmarkId, Long userId) {
        RecycleBin recycleBin = new RecycleBin();
        recycleBin.setBookmarkId(bookmarkId);
        recycleBin.setUserId(userId);
        recycleBinRepository.save(recycleBin);
    }

    public List<RecycleBin> findByUserId(Long userId) {
        return recycleBinRepository.findByUserId(userId);
    }

    public Bookmark restore(Long id) {
        RecycleBin recycleBin = recycleBinRepository.findById(id).orElse(null);
        if (recycleBin != null) {
            recycleBinRepository.delete(recycleBin);
            return bookmarkRepository.findById(recycleBin.getBookmarkId()).orElse(null);
        }
        return null;
    }

    public void permanentDelete(Long id) {
        RecycleBin recycleBin = recycleBinRepository.findById(id).orElse(null);
        if (recycleBin != null) {
            bookmarkRepository.deleteById(recycleBin.getBookmarkId());
            recycleBinRepository.delete(recycleBin);
        }
    }

    public void emptyRecycleBin(Long userId) {
        List<RecycleBin> recycleBinList = recycleBinRepository.findByUserId(userId);
        for (RecycleBin recycleBin : recycleBinList) {
            bookmarkRepository.deleteById(recycleBin.getBookmarkId());
        }
        recycleBinRepository.deleteAll(recycleBinList);
    }

    public void autoCleanup() {
        LocalDateTime threshold = LocalDateTime.now().minusDays(7);
        List<RecycleBin> expiredList = recycleBinRepository.findExpired(threshold);
        for (RecycleBin recycleBin : expiredList) {
            bookmarkRepository.deleteById(recycleBin.getBookmarkId());
        }
        recycleBinRepository.deleteAll(expiredList);
    }
}
