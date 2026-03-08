package com.twitter.tweet.dto;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TweetSearchResultDto {

    private Long id;
    private Long userId;
    private String content;
    private Instant createdAt;
}
