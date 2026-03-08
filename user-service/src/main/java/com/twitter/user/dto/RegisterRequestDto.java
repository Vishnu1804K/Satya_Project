package com.twitter.user.dto;

import com.twitter.user.validation.EmailDomain;
import com.twitter.user.validation.PasswordStrength;
import com.twitter.user.validation.ValidFirstName;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDto {

    @NotBlank(message = "Please provide a valid firstName")
    @ValidFirstName
    private String firstName;

    @NotBlank(message = "Please provide a valid email")
    @Email(message = "Please provide a valid email")
    @EmailDomain(accepted = {"com", "org", "in"})
    private String email;

    @NotBlank(message = "Please provide a valid password")
    @PasswordStrength
    @Size(min = 8, max = 16, message = "Please provide a valid password")
    private String password;

    @NotBlank(message = "Please provide a valid confirmPassword")
    private String confirmPassword;
}
