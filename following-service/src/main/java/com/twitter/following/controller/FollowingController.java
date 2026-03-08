package com.twitter.following.controller;

import com.twitter.following.dto.FollowResponseDto;
import com.twitter.following.service.FollowingService;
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
@Tag(name = "Following", description = "Follow/Unfollow users")
public class FollowingController {

    private final FollowingService followingService;

    @PostMapping("/{followerId}/follow/{followingId}")
    @Operation(summary = "Follow a user")
    public ResponseEntity<Void> follow(
            @PathVariable Long followerId,
            @PathVariable Long followingId) {
        followingService.follow(followerId, followingId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{followerId}/unfollow/{followingId}")
    @Operation(summary = "Unfollow a user")
    public ResponseEntity<Void> unfollow(
            @PathVariable Long followerId,
            @PathVariable Long followingId) {
        followingService.unfollow(followerId, followingId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{userId}/following")
    @Operation(summary = "List users I follow")
    public ResponseEntity<FollowResponseDto> getFollowing(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<Long> ids = followingService.getFollowing(userId, page, size);
        return ResponseEntity.ok(FollowResponseDto.builder().userIds(ids).build());
    }

    @GetMapping("/{userId}/followers")
    @Operation(summary = "List my followers")
    public ResponseEntity<FollowResponseDto> getFollowers(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        List<Long> ids = followingService.getFollowers(userId, page, size);
        return ResponseEntity.ok(FollowResponseDto.builder().userIds(ids).build());
    }

    @GetMapping("/{followerId}/following/{followingId}")
    @Operation(summary = "Check if following")
    public ResponseEntity<Map<String, Boolean>> isFollowing(
            @PathVariable Long followerId,
            @PathVariable Long followingId) {
        return ResponseEntity.ok(Map.of("following", followingService.isFollowing(followerId, followingId)));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "following-service"));
    }
}
