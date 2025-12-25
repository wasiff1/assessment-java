package com.xenius.service;

import com.xenius.dto.UserResponseDto;
import com.xenius.entity.UserEntity;
import com.xenius.exception.UserNotFoundException;
import com.xenius.repository.UserRepository;
import com.xenius.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponseDto getUserData(Long userId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return UserResponseDto.builder()
                .name(user.getName())
                .mobile(user.getMobile())
                .email(user.getEmail())
                .address(user.getAddress())
                .build();
    }
}
