package com.twitter.media.controller;

import com.twitter.media.service.MediaStorageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("${api.base-uri}")
@RequiredArgsConstructor
@Tag(name = "Media", description = "Upload and retrieve media")
public class MediaController {

    private final MediaStorageService mediaStorageService;

    @PostMapping("/upload")
    @Operation(summary = "Upload media (image/video/GIF)")
    public ResponseEntity<Map<String, String>> upload(
            @RequestParam("file") MultipartFile file,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {
        String url = mediaStorageService.store(file, userId != null ? userId : 0L);
        return ResponseEntity.ok(Map.of("url", url));
    }

    @GetMapping("/{filename}")
    @Operation(summary = "Get media by filename")
    public ResponseEntity<Resource> getFile(@PathVariable String filename) {
        Resource resource = mediaStorageService.load(filename);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                .body(resource);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "media-service"));
    }
}
