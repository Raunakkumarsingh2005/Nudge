package com.nudge.userservice.services;

import com.nudge.userservice.dtos.UserDto;
import com.nudge.userservice.dtos.UserInfoDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public interface UserService {
    ResponseEntity<Map<String, Object>> createUser(Map<String, Object> userDetails);

}
