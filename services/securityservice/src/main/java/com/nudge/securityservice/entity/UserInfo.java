package com.nudge.securityservice.entity;

import com.nudge.securityservice.constants.AuthServer;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserInfo {
    @Id
    private UUID userId;
    private String email;
    private AuthServer authServer;
}
