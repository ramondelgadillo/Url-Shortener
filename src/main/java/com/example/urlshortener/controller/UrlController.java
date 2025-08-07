package com.example.urlshortener.controller;

import com.example.urlshortener.service.UrlService;
import com.example.urlshortener.model.UrlMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    // DTO for shorten request
    public static class UrlRequest {
        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }

    // DTO for shorten response
    public static class UrlResponse {
        private String short_url;

        public UrlResponse(String short_url) {
            this.short_url = short_url;
        }

        public String getShort_url() {
            return short_url;
        }

        public void setShort_url(String short_url) {
            this.short_url = short_url;
        }
    }

    @PostMapping("/shorten")
    public ResponseEntity<UrlResponse> shortenUrl(@RequestBody UrlRequest request) {
        String shortCode = urlService.shortenUrl(request.getUrl());
        String shortUrl = "http://localhost:8080/" + shortCode;
        return ResponseEntity.ok(new UrlResponse(shortUrl));
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginal(@PathVariable String shortCode) {
        Optional<UrlMapping> mappingOpt = urlService.getOriginalUrl(shortCode);
        if (mappingOpt.isPresent()) {
            String originalUrl = mappingOpt.get().getOriginalUrl();
            return ResponseEntity.status(302).location(URI.create(originalUrl)).build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
