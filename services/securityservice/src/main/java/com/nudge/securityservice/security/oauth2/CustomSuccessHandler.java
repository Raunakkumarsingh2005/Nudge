package com.nudge.securityservice.security.oauth2;

import com.nudge.securityservice.constants.AuthServer;
import com.nudge.securityservice.entity.UserInfo;
import com.nudge.securityservice.repository.UserInfoRepository;
import com.nudge.securityservice.service.feignclient.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    private Logger logger = LoggerFactory.getLogger(CustomSuccessHandler.class);

    @Autowired
    private UserInfoRepository userInfoRepository;

    @Autowired
    private UserService userService;

    @Override
    @Transactional
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        OAuth2User user = (OAuth2User) authentication.getPrincipal();

        if (user == null) {
            logger.error("OAuth2User is null");
            return;
        }

        String email = user.getAttribute("email");
        logger.info("OAuth2 authentication successful for email: {}", email);

        // Check if user already exists in security service
        Optional<UserInfo> existingUser = userInfoRepository.findByEmail(email);

        if (existingUser.isPresent()) {
            logger.info("User already exists with email: {}", email);
            handleExistingUser(request, response, existingUser.get());
        } else {
            // Create new user
            UserInfo userInfo = createUser(request, response, user);
            if (userInfo != null) {
                logger.info("User has been created successfully");
                handleExistingUser(request, response, userInfo);
            } else {
                logger.error("Failed to create user");
            }
        }
    }

    private UserInfo createUser(HttpServletRequest request, HttpServletResponse response, OAuth2User user)
            throws ServletException, IOException {
        try {
            logger.info("Sending user details to user service");

            // Make request to user service
            ResponseEntity<Map<String, Object>> userDetails = userService.createUser(user.getAttributes());
            logger.info("Response received from user service: {}", userDetails);

            // Check if response is successful and body exists
            if (!userDetails.getStatusCode().is2xxSuccessful()) {
                logger.error("User service returned non-success status: {}", userDetails.getStatusCode());
                return null;
            }

            Map<String, Object> body = userDetails.getBody();

            if (body == null) {
                logger.error("User service returned null body");
                return null;
            }

            logger.info("Response body from user service: {}", body);

            // Validate required fields
            if (body.get("uuid") == null || body.get("email") == null) {
                logger.error("User service returned incomplete data. UUID: {}, Email: {}",
                        body.get("uuid"), body.get("email"));
                return null;
            }

            // Extract and convert UUID
            UUID userId;
            Object uuidObj = body.get("uuid");

            if (uuidObj instanceof String) {
                // Parse UUID from string
                try {
                    userId = UUID.fromString((String) uuidObj);
                    logger.info("Parsed UUID from string: {}", userId);
                } catch (IllegalArgumentException e) {
                    logger.error("Invalid UUID format: {}", uuidObj);
                    return null;
                }
            } else if (uuidObj instanceof UUID) {
                userId = (UUID) uuidObj;
                logger.info("UUID received directly: {}", userId);
            } else {
                logger.error("Unexpected UUID type: {}", uuidObj != null ? uuidObj.getClass() : "null");
                return null;
            }

            String email = body.get("email").toString();

            // Parse AuthServer from string
            AuthServer authServer;
            Object authServerObj = body.get("authserver");

            if (authServerObj == null) {
                logger.warn("AuthServer is null in response, defaulting to ZOOM");
                authServer = AuthServer.Zoom;
            } else if (authServerObj instanceof String) {
                try {
                    authServer = AuthServer.valueOf((String) authServerObj);
                    logger.info("Parsed AuthServer from string: {}", authServer);
                } catch (IllegalArgumentException e) {
                    logger.warn("Invalid authserver value: {}, defaulting to ZOOM", authServerObj);
                    authServer = AuthServer.Zoom;
                }
            } else {
                logger.warn("Unexpected authserver type: {}, defaulting to ZOOM",
                        authServerObj.getClass().getName());
                authServer = AuthServer.Zoom;
            }

            // Check one more time if user was created by another thread (race condition)
            Optional<UserInfo> existing = userInfoRepository.findByEmail(email);
            if (existing.isPresent()) {
                logger.info("User was created by another thread, using existing");
                return existing.get();
            }

            // Create and save UserInfo
            UserInfo userInfo = new UserInfo(userId, email, authServer);
            logger.info("Storing UserInfo in security service database");

            return userInfoRepository.save(userInfo);

        } catch (DataIntegrityViolationException e) {
            logger.warn("Duplicate key violation - user created by another thread: {}",
                    (Object) user.getAttribute("email"));
            String email = user.getAttribute("email");
            Optional<UserInfo> existingUser = userInfoRepository.findByEmail(email);
            return existingUser.orElse(null);

        } catch (ClassCastException e) {
            logger.error("Type casting error while processing user service response", e);
            return null;

        } catch (Exception e) {
            logger.error("Unexpected error creating user in security service", e);
            return null;
        }
    }

    private void handleExistingUser(HttpServletRequest request, HttpServletResponse response,
                                    UserInfo existingUser) throws ServletException, IOException {
        // Create session for existing user
        request.getSession().setAttribute("UserID", existingUser.getUserId());
        request.getSession().setAttribute("email", existingUser.getEmail());

        logger.info("Session created for user: {}", existingUser.getEmail());
    }
}