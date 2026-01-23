package com.nudge.userservice.controller;

import com.nudge.userservice.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> createUser(@RequestBody Map<String, Object> userDetails) {
        logger.info("========== USER CONTROLLER CREATE USER CALLED ==========");

        try {
            logger.info("Controller Step 1: Received request body: {}", userDetails);
            logger.info("Controller Step 1a: Request body is null: {}", userDetails == null);

            // ✅ Validate request body
            if (userDetails == null || userDetails.isEmpty()) {
                logger.error("Controller Step 2: Empty or null request body received");
                Map<String, Object> error = new HashMap<>();
                error.put("error", "Request body cannot be empty");
                return ResponseEntity.badRequest().body(error);
            }

            logger.info("Controller Step 2: Calling UserService.createUser()");

            // ✅ Call service
            ResponseEntity<Map<String, Object>> response = userService.createUser(userDetails);

            logger.info("Controller Step 3: Service returned response");
            logger.info("Controller Step 3a: Response status: {}", response.getStatusCode());
            logger.info("Controller Step 3b: Response body: {}", response.getBody());
            logger.info("Controller Step 3c: Response body is null: {}", response.getBody() == null);

            // ✅ Ensure response has body (defensive check)
            if (response.getBody() == null) {
                logger.error("Controller Step 4: Service returned null body - this should never happen!");
                Map<String, Object> error = new HashMap<>();
                error.put("error", "Internal error - no response body");
                ResponseEntity<Map<String, Object>> errorResponse = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
                logger.info("Controller Step 4a: Created error response: {}", errorResponse);
                return errorResponse;
            }

            logger.info("Controller Step 5: Returning response to client");
            logger.info("========== USER CONTROLLER RETURNING RESPONSE ==========");
            return response;

        } catch (Exception e) {
            // ✅ Catch any unexpected exceptions
            logger.error("========== CONTROLLER EXCEPTION ==========");
            logger.error("Controller exception class: {}", e.getClass().getName());
            logger.error("Controller exception message: {}", e.getMessage());
            logger.error("Controller stack trace:", e);

            Map<String, Object> error = new HashMap<>();
            error.put("error", "Internal server error");
            error.put("message", e.getMessage());
            ResponseEntity<Map<String, Object>> errorResponse = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
            logger.info("Controller error response: {}", errorResponse);
            return errorResponse;
        }
    }
}