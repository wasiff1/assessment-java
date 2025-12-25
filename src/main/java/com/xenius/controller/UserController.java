package com.xenius.controller;

import com.xenius.dto.UserResponseDto;
import com.xenius.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //http://localhost:8080/api/getuserdata?userId=1
    @GetMapping("/getuserdata")
    public UserResponseDto getUserData(@RequestParam Long userId) {
        return userService.getUserData(userId);
    }
}
