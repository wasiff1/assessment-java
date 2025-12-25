package com.xenius.dto;

import lombok.*;

@Getter
@AllArgsConstructor
@Builder
public class UserResponseDto {

    private String name;
    private String mobile;
    private String email;
    private String address;
}
