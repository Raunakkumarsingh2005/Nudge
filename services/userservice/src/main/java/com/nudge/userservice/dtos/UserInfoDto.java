package com.nudge.userservice.dtos;

import com.nudge.userservice.constants.AuthServer;
import lombok.AllArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
public class UserInfoDto {
    private UUID userId;
    private String email;
    private AuthServer meetingPlatform;
}
