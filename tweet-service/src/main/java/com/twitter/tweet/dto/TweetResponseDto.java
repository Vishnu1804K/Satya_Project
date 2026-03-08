package com.twitter.tweet.dto;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TweetResponseDto {

    private Long id;
    private Long userId;
    private String content;
    private String mediaUrls;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant scheduledAt;
}
