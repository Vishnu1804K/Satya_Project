package com.twitter.search.service;

import com.twitter.search.client.UserServiceClient;
import com.twitter.search.client.TweetServiceClient;
import com.twitter.search.dto.TweetSearchResultDto;
import com.twitter.search.dto.UserSearchResultDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SearchService {

    private final UserServiceClient userServiceClient;
    private final TweetServiceClient tweetServiceClient;

    public List<UserSearchResultDto> searchUsers(String query, int page, int size) {
        try {
            var response = userServiceClient.searchUsers(query, page, size);
            return response != null ? response : Collections.emptyList();
        } catch (Exception e) {
            log.warn("User search fallback: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    public List<TweetSearchResultDto> searchTweets(String query, int page, int size) {
        try {
            var response = tweetServiceClient.searchTweets(query, page, size);
            return response != null ? response : Collections.emptyList();
        } catch (Exception e) {
            log.warn("Tweet search fallback: {}", e.getMessage());
            return Collections.emptyList();
        }
    }
}
