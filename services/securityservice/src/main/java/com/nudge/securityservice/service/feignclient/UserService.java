package com.nudge.securityservice.service.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.Map;

@FeignClient(name = "USER-SERVICE", url = "http://localhost:8070")
public interface UserService {

    @PostMapping("api/users")
    ResponseEntity<Map<String, Object>> createUser(@RequestBody Map<String, Object> body);
}
