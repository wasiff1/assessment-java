package com.xenius.service;

import com.xenius.dto.UserResponseDto;

public interface UserService {
    UserResponseDto getUserData(Long userId);
}
