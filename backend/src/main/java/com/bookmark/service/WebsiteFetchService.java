package com.bookmark.service;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
public class WebsiteFetchService {
    
    private static final Logger logger = LoggerFactory.getLogger(WebsiteFetchService.class);
    
    private final OkHttpClient client = new OkHttpClient();
    
    public Map<String, String> fetchWebsiteInfo(String url) {
        Map<String, String> result = new HashMap<>();
        
        try {
            Request request = new Request.Builder()
                    .url(url)
                    .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36")
                    .build();
            
            Response response = client.newCall(request).execute();
            
            if (!response.isSuccessful()) {
                logger.error("Failed to fetch website: {}", response.code());
                return result;
            }
            
            String html = response.body().string();
            Document doc = Jsoup.parse(html);
            
            String title = doc.title();
            if (title != null && !title.isEmpty()) {
                result.put("title", title);
            }
            
            String description = getDescription(doc);
            if (description != null && !description.isEmpty()) {
                result.put("description", description);
            }
            
            String favicon = getFavicon(doc, url);
            if (favicon != null && !favicon.isEmpty()) {
                result.put("favicon", favicon);
            }
            
            String coverImage = getCoverImage(doc, url);
            if (coverImage != null && !coverImage.isEmpty()) {
                result.put("coverImage", coverImage);
            }
            
            logger.info("Successfully fetched website info for: {}", url);
            
        } catch (IOException e) {
            logger.error("Error fetching website info for {}: {}", url, e.getMessage());
        }
        
        return result;
    }
    
    private String getDescription(Document doc) {
        String description = null;
        
        Element metaDescription = doc.selectFirst("meta[name=description]");
        if (metaDescription != null) {
            description = metaDescription.attr("content");
        }
        
        if (description == null || description.isEmpty()) {
            Element ogDescription = doc.selectFirst("meta[property=og:description]");
            if (ogDescription != null) {
                description = ogDescription.attr("content");
            }
        }
        
        return description;
    }
    
    private String getFavicon(Document doc, String baseUrl) {
        String favicon = null;
        
        Element linkFavicon = doc.selectFirst("link[rel~=icon]");
        if (linkFavicon != null) {
            favicon = linkFavicon.attr("href");
        }
        
        if (favicon == null || favicon.isEmpty()) {
            Element appleTouchIcon = doc.selectFirst("link[rel=apple-touch-icon]");
            if (appleTouchIcon != null) {
                favicon = appleTouchIcon.attr("href");
            }
        }
        
        if (favicon != null && !favicon.isEmpty()) {
            if (favicon.startsWith("//")) {
                favicon = "https:" + favicon;
            } else if (favicon.startsWith("/")) {
                favicon = baseUrl + favicon;
            } else if (!favicon.startsWith("http")) {
                String base = baseUrl.substring(0, baseUrl.lastIndexOf("/"));
                favicon = base + "/" + favicon;
            }
        }
        
        return favicon;
    }
    
    private String getCoverImage(Document doc, String baseUrl) {
        String coverImage = null;
        
        Element ogImage = doc.selectFirst("meta[property=og:image]");
        if (ogImage != null) {
            coverImage = ogImage.attr("content");
        }
        
        if (coverImage == null || coverImage.isEmpty()) {
            Element twitterImage = doc.selectFirst("meta[name=twitter:image]");
            if (twitterImage != null) {
                coverImage = twitterImage.attr("content");
            }
        }
        
        if (coverImage == null || coverImage.isEmpty()) {
            Element firstImage = doc.selectFirst("img");
            if (firstImage != null) {
                coverImage = firstImage.attr("src");
            }
        }
        
        if (coverImage != null && !coverImage.isEmpty()) {
            if (coverImage.startsWith("//")) {
                coverImage = "https:" + coverImage;
            } else if (coverImage.startsWith("/")) {
                coverImage = baseUrl + coverImage;
            } else if (!coverImage.startsWith("http")) {
                String base = baseUrl.substring(0, baseUrl.lastIndexOf("/"));
                coverImage = base + "/" + coverImage;
            }
        }
        
        return coverImage;
    }
}
