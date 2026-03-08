package com.twitter.user.dto;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileUpdateDto {

    private String profilePictureUrl;
    private String coverPhotoUrl;

    @Size(max = 160, message = "Please provide a valid bio")
    private String bio;

    private String location;
    private String website;
}
