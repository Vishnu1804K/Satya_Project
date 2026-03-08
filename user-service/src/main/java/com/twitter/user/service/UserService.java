package com.twitter.user.service;

import com.twitter.user.dto.*;
import com.twitter.user.entity.User;
import org.springframework.data.domain.Pageable;
import com.twitter.user.exception.EmailAlreadyRegisteredException;
import com.twitter.user.exception.InvalidCredentialsException;
import com.twitter.user.exception.ResourceNotFoundException;
import com.twitter.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDto register(RegisterRequestDto dto) {
        if (!Objects.equals(dto.getPassword(), dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyRegisteredException("Email is already registered");
        }
        User user = User.builder()
                .firstName(dto.getFirstName().trim())
                .email(dto.getEmail().trim().toLowerCase())
                .passwordHash(passwordEncoder.encode(dto.getPassword()))
                .username("user_" + UUID.randomUUID().toString().substring(0, 8))
                .build();
        user = userRepository.save(user);
        return modelMapper.map(user, UserResponseDto.class);
    }

    public UserResponseDto login(LoginRequestDto dto) {
        User user = userRepository.findByEmail(dto.getEmail().trim().toLowerCase())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));
        if (!passwordEncoder.matches(dto.getPassword(), user.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        return modelMapper.map(user, UserResponseDto.class);
    }

    public UserResponseDto getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return modelMapper.map(user, UserResponseDto.class);
    }

    public UserResponseDto updateProfile(Long userId, ProfileUpdateDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Optional.ofNullable(dto.getProfilePictureUrl()).ifPresent(user::setProfilePictureUrl);
        Optional.ofNullable(dto.getCoverPhotoUrl()).ifPresent(user::setCoverPhotoUrl);
        Optional.ofNullable(dto.getBio()).ifPresent(user::setBio);
        Optional.ofNullable(dto.getLocation()).ifPresent(user::setLocation);
        Optional.ofNullable(dto.getWebsite()).ifPresent(user::setWebsite);
        user = userRepository.save(user);
        return modelMapper.map(user, UserResponseDto.class);
    }

    public java.util.List<UserSearchResultDto> search(String q, int page, int size) {
        Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size);
        return userRepository.findByFirstNameContainingIgnoreCaseOrUsernameContainingIgnoreCase(q, q, pageable)
                .stream()
                .map(u -> UserSearchResultDto.builder()
                        .id(u.getId())
                        .firstName(u.getFirstName())
                        .username(u.getUsername())
                        .profilePictureUrl(u.getProfilePictureUrl())
                        .bio(u.getBio())
                        .build())
                .toList();
    }
}
