package com.twitter.user.service;

import com.twitter.user.dto.RegisterRequestDto;
import com.twitter.user.dto.UserResponseDto;
import com.twitter.user.entity.User;
import com.twitter.user.exception.EmailAlreadyRegisteredException;
import com.twitter.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private org.modelmapper.ModelMapper modelMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void register_whenEmailNotExists_createsUser() {
        RegisterRequestDto dto = RegisterRequestDto.builder()
                .firstName("John")
                .email("john@example.com")
                .password("Pass1!word")
                .confirmPassword("Pass1!word")
                .build();
        when(userRepository.existsByEmail("john@example.com")).thenReturn(false);
        when(passwordEncoder.encode(anyString())).thenReturn("hashed");
        User saved = User.builder().id(1L).firstName("John").email("john@example.com").build();
        when(userRepository.save(any(User.class))).thenReturn(saved);
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(1L);
        responseDto.setFirstName("John");
        when(modelMapper.map(saved, UserResponseDto.class)).thenReturn(responseDto);

        UserResponseDto result = userService.register(dto);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getFirstName()).isEqualTo("John");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void register_whenEmailExists_throws() {
        RegisterRequestDto dto = RegisterRequestDto.builder()
                .firstName("John")
                .email("john@example.com")
                .password("Pass1!word")
                .confirmPassword("Pass1!word")
                .build();
        when(userRepository.existsByEmail("john@example.com")).thenReturn(true);

        assertThatThrownBy(() -> userService.register(dto))
                .isInstanceOf(EmailAlreadyRegisteredException.class)
                .hasMessageContaining("already registered");
    }

    @Test
    void register_whenPasswordsDoNotMatch_throws() {
        RegisterRequestDto dto = RegisterRequestDto.builder()
                .firstName("John")
                .email("john@example.com")
                .password("Pass1!word")
                .confirmPassword("Other1!word")
                .build();
        when(userRepository.existsByEmail(anyString())).thenReturn(false);

        assertThatThrownBy(() -> userService.register(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Passwords do not match");
    }
}
