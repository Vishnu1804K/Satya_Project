package com.twitter.search.controller;

import com.twitter.search.dto.TweetSearchResultDto;
import com.twitter.search.dto.UserSearchResultDto;
import com.twitter.search.service.SearchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("${api.base-uri}")
@RequiredArgsConstructor
@Tag(name = "Search", description = "Search users and tweets")
public class SearchController {

    private final SearchService searchService;

    @GetMapping("/users")
    @Operation(summary = "Search users")
    public ResponseEntity<List<UserSearchResultDto>> searchUsers(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<UserSearchResultDto> results = searchService.searchUsers(q, page, size);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/tweets")
    @Operation(summary = "Search tweets")
    public ResponseEntity<List<TweetSearchResultDto>> searchTweets(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<TweetSearchResultDto> results = searchService.searchTweets(q, page, size);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "search-service"));
    }
}
