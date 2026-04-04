package com.bookmark.service;

import com.bookmark.entity.Bookmark;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class LinkCheckService {
    @Autowired
    private BookmarkService bookmarkService;

    private final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .build();

    public Map<Long, Boolean> checkLinks(Long userId) {
        Map<Long, Boolean> results = new HashMap<>();
        List<Bookmark> bookmarks = bookmarkService.findByUserId(userId);
        
        for (Bookmark bookmark : bookmarks) {
            boolean isValid = checkLink(bookmark.getUrl());
            results.put(bookmark.getId(), isValid);
        }
        
        return results;
    }

    public boolean checkLink(String url) {
        try {
            Request request = new Request.Builder()
                    .url(url)
                    .head()
                    .build();
            
            try (Response response = client.newCall(request).execute()) {
                return response.isSuccessful();
            }
        } catch (IOException e) {
            return false;
        }
    }

    public boolean checkBookmark(Long bookmarkId) {
        Bookmark bookmark = bookmarkService.findById(bookmarkId);
        if (bookmark != null) {
            return checkLink(bookmark.getUrl());
        }
        return false;
    }
}
