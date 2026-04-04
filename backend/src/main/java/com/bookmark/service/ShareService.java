package com.bookmark.service;

import com.bookmark.entity.Bookmark;
import com.bookmark.entity.Share;
import com.bookmark.repository.BookmarkRepository;
import com.bookmark.repository.ShareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ShareService {
    @Autowired
    private ShareRepository shareRepository;
    
    @Autowired
    private BookmarkRepository bookmarkRepository;

    public Share createShare(Long bookmarkId, Long userId) {
        Share share = new Share();
        share.setBookmarkId(bookmarkId);
        share.setUserId(userId);
        share.setShareCode(UUID.randomUUID().toString());
        share.setExpiresAt(LocalDateTime.now().plusDays(7));
        return shareRepository.save(share);
    }

    public List<Share> findByUserId(Long userId) {
        return shareRepository.findByUserId(userId);
    }

    public Share findByShareCode(String shareCode) {
        return shareRepository.findByShareCode(shareCode);
    }

    public Bookmark getSharedBookmark(String shareCode) {
        Share share = findByShareCode(shareCode);
        if (share != null && share.getExpiresAt().isAfter(LocalDateTime.now())) {
            return bookmarkRepository.findById(share.getBookmarkId()).orElse(null);
        }
        return null;
    }

    public void delete(Long id) {
        shareRepository.deleteById(id);
    }
}
