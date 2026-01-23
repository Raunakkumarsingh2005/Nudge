package com.nudge.userservice.services.Impl;

import com.nudge.userservice.constants.AuthServer;
import com.nudge.userservice.entity.Users;
import com.nudge.userservice.repository.UserRepository;
import com.nudge.userservice.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    UserRepository userRepository;

    @Override
    @Transactional
    public ResponseEntity<Map<String, Object>> createUser(Map<String, Object> userDetails) {
        logger.info("========== USER SERVICE CREATE USER CALLED ==========");
        ResponseEntity<Map<String, Object>> response = null;

        try {
            logger.info("Step 1: Received userDetails: {}", userDetails);

            // Validate input
            if (userDetails == null) {
                logger.error("Step 2: userDetails is null - RETURNING BAD REQUEST");
                response = ResponseEntity.badRequest().body(createErrorResponse("User details cannot be null"));
                logger.info("Response created: {}", response);
                return response;
            }

            if (!userDetails.containsKey("email")) {
                logger.error("Step 2: email field is missing - RETURNING BAD REQUEST");
                response = ResponseEntity.badRequest().body(createErrorResponse("Email is required"));
                logger.info("Response created: {}", response);
                return response;
            }

            String email = userDetails.get("email").toString();
            logger.info("Step 2: Processing user with email: {}", email);

            // Check if user already exists
            logger.info("Step 3: Checking if user exists in database");
            Optional<Users> existingUser = userRepository.findByEmail(email);

            Users user;
            if (existingUser.isPresent()) {
                logger.info("Step 4: User already exists with email: {}, returning existing user", email);
                user = existingUser.get();
                logger.info("Step 4a: Existing user UUID: {}", user.getUserId());
            } else {
                logger.info("Step 4: User does not exist, creating new user");

                // Create new user - let Hibernate generate UUID
                user = new Users();
                logger.info("Step 4a: Empty user object created");

                user.setZoomUserId(userDetails.get("id") != null ? userDetails.get("id").toString() : null);
                logger.info("Step 4b: ZoomUserId set");

                user.setZoomAccountId(userDetails.get("account_id") != null ? userDetails.get("account_id").toString() : null);
                logger.info("Step 4c: ZoomAccountId set");

                user.setFullName(userDetails.get("display_name") != null ? userDetails.get("display_name").toString() : null);
                logger.info("Step 4d: FullName set");

                user.setEmail(email);
                logger.info("Step 4e: Email set");

                user.setZoomPfpUrl(userDetails.get("pic_url") != null ? userDetails.get("pic_url").toString() : null);
                logger.info("Step 4f: ZoomPfpUrl set");

                user.setMeetingPlatform(AuthServer.Zoom);
                logger.info("Step 4g: MeetingPlatform set to ZOOM");

                logger.info("Step 5: New User object created, now saving to database");

                // Save user to database
                user = userRepository.save(user);
                logger.info("Step 6: User saved in database with UUID: {}", user.getUserId());
            }

            logger.info("Step 7: Creating response map");

            // Create response map with basic user info
            Map<String, Object> map = new HashMap<>();
            logger.info("Step 7a: HashMap created");

            map.put("uuid", user.getUserId());
            logger.info("Step 7b: UUID added to map: {}", user.getUserId());

            map.put("email", user.getEmail());
            logger.info("Step 7c: Email added to map: {}", user.getEmail());

            // Send AuthServer as STRING to avoid serialization issues across microservices
            String authServerValue = user.getMeetingPlatform() != null ? user.getMeetingPlatform().name() : "ZOOM";
            map.put("authserver", authServerValue);
            logger.info("Step 7d: AuthServer added to map: {}", authServerValue);

            logger.info("Step 8: BasicUserInfo map created: {}", map);
            logger.info("Step 8a: Map size: {}, Map is empty: {}", map.size(), map.isEmpty());

            response = ResponseEntity.ok(map);
            logger.info("Step 9: ResponseEntity created with status: {}", response.getStatusCode());
            logger.info("Step 9a: Response body: {}", response.getBody());
            logger.info("Step 9b: Response body is null: {}", response.getBody() == null);

            logger.info("========== USER SERVICE RETURNING RESPONSE ==========");
            return response;

        } catch (Exception e) {
            logger.error("========== EXCEPTION IN USER SERVICE ==========");
            logger.error("Exception class: {}", e.getClass().getName());
            logger.error("Exception message: {}", e.getMessage());
            logger.error("Stack trace:", e);

            response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Failed to create user: " + e.getMessage()));
            logger.info("Error response created: {}", response);
            logger.info("Error response body: {}", response.getBody());

            return response;
        }
    }

    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> errorMap = new HashMap<>();
        errorMap.put("error", message);
        return errorMap;
    }
}