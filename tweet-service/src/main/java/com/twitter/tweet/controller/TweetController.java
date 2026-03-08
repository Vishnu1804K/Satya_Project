package com.twitter.tweet.controller;

import com.twitter.tweet.dto.TweetRequestDto;
import com.twitter.tweet.dto.TweetResponseDto;
import com.twitter.tweet.service.TweetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("${api.base-uri}")
@RequiredArgsConstructor
@Tag(name = "Tweet", description = "Tweet CRUD")
public class TweetController {

    private final TweetService tweetService;

    @PostMapping
    @Operation(summary = "Create tweet")
    public ResponseEntity<TweetResponseDto> create(
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @Valid @RequestBody TweetRequestDto dto) {
        Long uid = userId != null ? userId : 1L; // TODO: from auth when gateway passes it
        return ResponseEntity.status(HttpStatus.CREATED).body(tweetService.create(uid, dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get tweet by ID")
    public ResponseEntity<TweetResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(tweetService.getById(id));
    }

    @GetMapping("/search")
    @Operation(summary = "Search tweets")
    public ResponseEntity<java.util.List<com.twitter.tweet.dto.TweetSearchResultDto>> search(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(tweetService.search(q, page, size));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get tweets by user")
    public ResponseEntity<Page<TweetResponseDto>> getByUserId(@PathVariable Long userId, Pageable pageable) {
        return ResponseEntity.ok(tweetService.getByUserId(userId, pageable));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update tweet")
    public ResponseEntity<TweetResponseDto> update(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", required = false) Long userId,
            @Valid @RequestBody TweetRequestDto dto) {
        Long uid = userId != null ? userId : 1L;
        return ResponseEntity.ok(tweetService.update(id, uid, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete tweet")
    public ResponseEntity<Void> delete(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {
        Long uid = userId != null ? userId : 1L;
        tweetService.delete(id, uid);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "tweet-service"));
    }
}
