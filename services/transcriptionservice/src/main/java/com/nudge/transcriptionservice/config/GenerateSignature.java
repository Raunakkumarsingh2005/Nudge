package com.nudge.transcriptionservice.config;

import org.springframework.beans.factory.annotation.Value;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

public class GenerateSignature {

    @Value("${zoom.client.Id}")
    private String clientId;

    @Value("${zoom.client.secret}")
    private String clientSecret;

    public String generateSignature(String meetingUuid, String rtmsStreamId) {
        try {
            // Create the message string
            String message = String.format("%s,%s,%s", clientId, meetingUuid, rtmsStreamId);

            // Create HMAC SHA256 instance
            Mac hmacSha256 = Mac.getInstance("HmacSHA256");

            // Initialize with the secret key
            SecretKeySpec secretKey = new SecretKeySpec(
                    clientSecret.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256"
            );
            hmacSha256.init(secretKey);

            // Generate the signature
            byte[] signatureBytes = hmacSha256.doFinal(message.getBytes(StandardCharsets.UTF_8));

            // Convert to hexadecimal string
            String signature = bytesToHex(signatureBytes);

            return signature;

        } catch (Exception e) {
            throw new RuntimeException("Error generating signature", e);
        }
    }

    // Helper method to convert bytes to hex string
    private String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
