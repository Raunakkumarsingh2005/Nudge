package com.nudge.transcriptionservice.config;

import com.nudge.transcriptionservice.dto.KeepAliveRequest;
import com.nudge.transcriptionservice.dto.KeepAliveResponse;
import com.nudge.transcriptionservice.dto.SignalingHandshakeRequest;
import com.nudge.transcriptionservice.dto.SignalingHandshakeResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

public class SignalingWebSocketHandler extends TextWebSocketHandler {
    private static final Logger logger = LoggerFactory.getLogger(SignalingWebSocketHandler.class);

    private final String meetingUuid;
    private final String rtmsStreamId;
    private final ObjectMapper objectMapper;
    private final GenerateSignature signatureGenerator;
    private final MediaConnectionCallback callback;

    public SignalingWebSocketHandler(String meetingUuid, String rtmsStreamId, ObjectMapper objectMapper,  MediaConnectionCallback callback) {
        this.meetingUuid = meetingUuid;
        this.rtmsStreamId = rtmsStreamId;
        this.objectMapper = objectMapper;
        this.signatureGenerator = new GenerateSignature();
        this.callback =  callback;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        logger.debug("Connection established");

        // generate signature
        String signature = signatureGenerator.generateSignature(meetingUuid, rtmsStreamId);

        SignalingHandshakeRequest request = new SignalingHandshakeRequest(1, 1, 0, meetingUuid, rtmsStreamId, signature);

        String json = objectMapper.writeValueAsString(request);


        try{
            session.sendMessage(new TextMessage(json));
            logger.debug("SignalingHandshakeRequest sent");
        } catch (IOException e) {
            logger.error("IOException while sending SignalingHandshakeRequest : {}", e.getMessage());
        }

    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {

        String payload = message.getPayload();
        Map<String, Object> msg = objectMapper.readValue(payload, new TypeReference<Map<String, Object>>() {});
        int msgType = (Integer) msg.get("msg_type");

        if (msgType == 2) {
            logger.debug("received SignalingHandshakeResponse");

            // handle this situation in separate helper method
            handleSignalingHandshakeResponse(session, payload);
        } else if (msgType == 12) {
            logger.debug("received keepAliveRequest");

            // handle this in separate method
            handleKeepAliveRequest(session, payload);
        } else {
            logger.warn("received unknown message type : {}", msgType);
        }
    }

    private void handleSignalingHandshakeResponse(WebSocketSession session, String payload) {
        try {
            SignalingHandshakeResponse response = objectMapper.readValue(payload, SignalingHandshakeResponse.class);

            if (response.getStatusCode() == 0) {
                logger.debug("signaling Handshake successful");

                logger.debug("fetching transcript url");
                String transcriptUrl = response.getMediaServer().get("server_urls").get("transcript");

                if (transcriptUrl != null) {
                    logger.info("Transcript url : {}",  transcriptUrl);

                    callback.onMediaServerReady(transcriptUrl, meetingUuid, rtmsStreamId, session);
                    logger.debug("error getting transcription");
                } else {
                    logger.warn("Transcript url is null");
                }
            } else {
                logger.error("signaling Handshake failed, Status code : {}, Reason : {}", response.getStatusCode(), response.getReason());
                session.close();
            }
        } catch (Exception e) {
            logger.error("Exception while sending SignalingHandshakeResponse : {}", e.getMessage());
        }
    }


    private void handleKeepAliveRequest(WebSocketSession session, String payload) {
        try {
            // Parse keep-alive request
            KeepAliveRequest keepAliveRequest = objectMapper.readValue(payload, KeepAliveRequest.class);

            logger.debug("Received KEEP_ALIVE_REQ, responding with KEEP_ALIVE_RESP");

            // Create keep-alive response
            KeepAliveResponse keepAliveResponse = new KeepAliveResponse(
                    13,  // msg_type: KEEP_ALIVE_RESP
                    keepAliveRequest.getTimestamp()
            );

            // Convert to JSON and send
            String json = objectMapper.writeValueAsString(keepAliveResponse);

            session.sendMessage(new TextMessage(json));

            logger.debug("Sent KEEP_ALIVE_RESP");

        } catch (Exception e) {
            logger.error("Error handling keep-alive request", e);
        }
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        logger.error("Signaling WebSocket error for meeting {}: {}", meetingUuid, exception.getMessage(), exception);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        logger.info("Signaling WebSocket closed for meeting {}. Status: {}, Reason: {}",
                meetingUuid, status.getCode(), status.getReason());
    }

    // Callback interface for triggering media connection
    @FunctionalInterface
    public interface MediaConnectionCallback {
        void onMediaServerReady(String transcriptUrl, String meetingUuid,
                                String rtmsStreamId, WebSocketSession signalingSession);
    }
}
