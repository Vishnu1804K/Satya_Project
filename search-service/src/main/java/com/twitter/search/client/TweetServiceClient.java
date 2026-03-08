package com.twitter.search.client;

import com.twitter.search.dto.TweetSearchResultDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "tweet-service", path = "/api/tweets")
public interface TweetServiceClient {

    @GetMapping("/search")
    List<TweetSearchResultDto> searchTweets(
            @RequestParam("q") String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size);
}
