package com.bookmark.controller;

import com.bookmark.service.WebsiteFetchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/website")
public class WebsiteFetchController {
    
    @Autowired
    private WebsiteFetchService websiteFetchService;
    
    @PostMapping("/fetch")
    public Map<String, String> fetchWebsiteInfo(@RequestBody Map<String, String> request) {
        String url = request.get("url");
        if (url == null || url.isEmpty()) {
            return Map.of("error", "URL不能为空");
        }
        
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://" + url;
        }
        
        return websiteFetchService.fetchWebsiteInfo(url);
    }
}
