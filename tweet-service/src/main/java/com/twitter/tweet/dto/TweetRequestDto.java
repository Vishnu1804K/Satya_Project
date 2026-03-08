package com.twitter.tweet.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TweetRequestDto {

    @NotBlank(message = "Please provide a valid content")
    @Size(max = 280, message = "Tweet must not exceed 280 characters")
    private String content;

    private String mediaUrls; // optional
    private Instant scheduledAt; // optional, for schedule-for-later
}
