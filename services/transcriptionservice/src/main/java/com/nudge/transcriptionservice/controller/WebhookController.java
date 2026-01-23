package com.nudge.transcriptionservice.controller;

import com.nudge.transcriptionservice.dto.WebhookEventRequestDto;
import com.nudge.transcriptionservice.dto.ChallengeResponseDto;
import com.nudge.transcriptionservice.service.WebhookRequestHandlerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;


@RestController
public class WebhookController {

    private static final Logger log = LoggerFactory.getLogger(WebhookController.class);

    @Value("${zoom.secret.token}")
    private String secret;

    @Autowired
    private WebhookRequestHandlerService  webhookRequestHandlerService;

//     code written only to use at the time of url validation
    @PostMapping("/webhook")
    public ResponseEntity<ChallengeResponseDto> urlValidation(@RequestBody WebhookEventRequestDto body) throws NoSuchAlgorithmException, InvalidKeyException {
        String plainToken = body.getPayload().get("plainToken");
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        mac.init(keySpec);

        // Generate the HMAC hash
        byte[] hmac = mac.doFinal(plainToken.getBytes(StandardCharsets.UTF_8));

        // Convert to hex format
        StringBuilder hexString = new StringBuilder();
        for (byte b : hmac) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }

        ChallengeResponseDto response = new ChallengeResponseDto(plainToken, hexString.toString());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


//    @PostMapping("/webhook")
//    public ResponseEntity<?> webhook(@RequestBody WebhookEventRequestDto body) {
//        if (body.getEvent().equals("meeting.started")) {
//            log.info("meeting rtms started");
//        }
//        return webhookRequestHandlerService.webhookHandler(body);
//    }
}
