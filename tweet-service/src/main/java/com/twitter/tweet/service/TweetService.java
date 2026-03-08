package com.twitter.tweet.service;

import com.twitter.tweet.dto.TweetRequestDto;
import com.twitter.tweet.dto.TweetResponseDto;
import com.twitter.tweet.dto.TweetSearchResultDto;
import com.twitter.tweet.entity.Tweet;
import com.twitter.tweet.exception.ResourceNotFoundException;
import com.twitter.tweet.repository.TweetRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class TweetService {

    private final TweetRepository tweetRepository;
    private final ModelMapper modelMapper;

    public TweetResponseDto create(Long userId, TweetRequestDto dto) {
        Tweet tweet = Tweet.builder()
                .userId(userId)
                .content(dto.getContent().trim())
                .mediaUrls(dto.getMediaUrls())
                .scheduledAt(dto.getScheduledAt())
                .build();
        tweet = tweetRepository.save(tweet);
        return modelMapper.map(tweet, TweetResponseDto.class);
    }

    public TweetResponseDto getById(Long id) {
        Tweet tweet = tweetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tweet not found"));
        return modelMapper.map(tweet, TweetResponseDto.class);
    }

    public Page<TweetResponseDto> getByUserId(Long userId, Pageable pageable) {
        return tweetRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable)
                .map(t -> modelMapper.map(t, TweetResponseDto.class));
    }

    public TweetResponseDto update(Long id, Long userId, TweetRequestDto dto) {
        Tweet tweet = tweetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tweet not found"));
        if (!tweet.getUserId().equals(userId)) {
            throw new ResourceNotFoundException("Tweet not found");
        }
        tweet.setContent(dto.getContent().trim());
        if (dto.getMediaUrls() != null) tweet.setMediaUrls(dto.getMediaUrls());
        tweet = tweetRepository.save(tweet);
        return modelMapper.map(tweet, TweetResponseDto.class);
    }

    public void delete(Long id, Long userId) {
        Tweet tweet = tweetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tweet not found"));
        if (!tweet.getUserId().equals(userId)) {
            throw new ResourceNotFoundException("Tweet not found");
        }
        tweetRepository.delete(tweet);
    }

    public java.util.List<TweetSearchResultDto> search(String q, int page, int size) {
        Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size);
        return tweetRepository.searchByContent(q, pageable)
                .stream()
                .map(t -> TweetSearchResultDto.builder()
                        .id(t.getId())
                        .userId(t.getUserId())
                        .content(t.getContent())
                        .createdAt(t.getCreatedAt())
                        .build())
                .toList();
    }
}
