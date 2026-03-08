package com.twitter.following.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FollowResponseDto {

    private List<Long> userIds; // list of user IDs (followers or following)
}
