package com.nudge.transcriptionservice.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ChallengeResponseDto {
    private String plainToken;
    private String encryptedToken;
}
