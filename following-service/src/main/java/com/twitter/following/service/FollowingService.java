package com.twitter.following.service;

import com.twitter.following.entity.Follow;
import com.twitter.following.repository.FollowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class FollowingService {

    private final FollowRepository followRepository;

    public void follow(Long followerId, Long followingId) {
        if (followerId.equals(followingId)) return;
        if (followRepository.existsByFollowerIdAndFollowingId(followerId, followingId)) return;
        Follow follow = Follow.builder()
                .followerId(followerId)
                .followingId(followingId)
                .build();
        followRepository.save(follow);
    }

    public void unfollow(Long followerId, Long followingId) {
        followRepository.findByFollowerIdAndFollowingId(followerId, followingId)
                .ifPresent(followRepository::delete);
    }

    public List<Long> getFollowing(Long userId, int page, int size) {
        return followRepository.findByFollowerId(userId, PageRequest.of(page, size))
                .stream()
                .map(Follow::getFollowingId)
                .collect(Collectors.toList());
    }

    public List<Long> getFollowers(Long userId, int page, int size) {
        return followRepository.findByFollowingId(userId, PageRequest.of(page, size))
                .stream()
                .map(Follow::getFollowerId)
                .collect(Collectors.toList());
    }

    public boolean isFollowing(Long followerId, Long followingId) {
        return followRepository.existsByFollowerIdAndFollowingId(followerId, followingId);
    }
}
