package com.twitter.user.dto;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {

    private Long id;
    private String firstName;
    private String email;
    private String username;
    private String profilePictureUrl;
    private String coverPhotoUrl;
    private String bio;
    private String location;
    private String website;
    private Instant createdAt;
}
