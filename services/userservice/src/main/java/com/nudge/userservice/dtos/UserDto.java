package com.nudge.userservice.dtos;

import com.nudge.userservice.constants.AuthServer;
import com.nudge.userservice.constants.TaskPlatforms;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class UserDto {
    @NotEmpty(message = "Name cannot be empty")
    private String name;

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Enter a valid email id")
    private String email;

    private AuthServer meetingPlatform;

    private TaskPlatforms taskPlatform;
}
