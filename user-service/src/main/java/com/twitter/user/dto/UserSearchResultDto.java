package com.twitter.user.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserSearchResultDto {

    private Long id;
    private String firstName;
    private String username;
    private String profilePictureUrl;
    private String bio;
}
