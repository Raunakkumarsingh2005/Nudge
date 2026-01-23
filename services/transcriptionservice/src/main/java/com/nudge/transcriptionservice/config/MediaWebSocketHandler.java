package com.nudge.transcriptionservice.config;

import com.nudge.transcriptionservice.dto.*;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.Map;

public class MediaWebSocketHandler extends TextWebSocketHandler {

    private static final Logger log = LoggerFactory.getLogger(MediaWebSocketHandler.class);

    private final String meetingUuid;
    private final String rtmsStreamId;
    private final ObjectMapper objectMapper;
    private final GenerateSignature signatureGenerator;
    private final WebSocketSession signalingSession; // IMPORTANT

    public MediaWebSocketHandler(
            String meetingUuid,
            String rtmsStreamId,
            ObjectMapper objectMapper,
            GenerateSignature signatureGenerator,
            WebSocketSession signalingSession
    ) {
        this.meetingUuid = meetingUuid;
        this.rtmsStreamId = rtmsStreamId;
        this.objectMapper = objectMapper;
        this.signatureGenerator = signatureGenerator;
        this.signalingSession = signalingSession;
    }

    /**
     * 1️⃣ Media WebSocket connected → send media handshake (msg_type = 3)
     */
    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        try {
            log.info("Media WebSocket connected");

            String signature = signatureGenerator.generateSignature(meetingUuid, rtmsStreamId);

            MediaHandshakeRequest handshake = new MediaHandshakeRequest();
            handshake.setMsgType(3);                 // DATA_HAND_SHAKE_REQ
            handshake.setProtocolVersion(1);
            handshake.setSequence(0);
            handshake.setMeetingUuid(meetingUuid);
            handshake.setRtmsStreamId(rtmsStreamId);
            handshake.setSignature(signature);
            handshake.setMediaType(8);               // TRANSCRIPT ONLY

            String json = objectMapper.writeValueAsString(handshake);

            synchronized (session) {
                session.sendMessage(new TextMessage(json));
            }

            log.info("Media handshake sent (mediaType=8)");

        } catch (Exception e) {
            log.error("Failed to send media handshake", e);
        }
    }

    /**
     * 2️⃣ Handle incoming media messages
     */
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) {
        try {
            String payload = message.getPayload();

            Map<String, Object> base =
                    objectMapper.readValue(payload, new TypeReference<>() {
                    });

            int msgType = ((Number) base.get("msg_type")).intValue();

            switch (msgType) {

                case 4 -> handleMediaHandshakeResponse(session, payload);

                case 17 -> handleTranscriptData(payload);

                case 12 -> handleKeepAliveRequest(session, payload);

                default -> log.debug("Unknown media msg_type: {}", msgType);
            }

        } catch (Exception e) {
            log.error("Error handling media message", e);
        }
    }

    /**
     * 3️⃣ Media handshake response → send CLIENT_READY_ACK to SIGNALING WS
     */
    private void handleMediaHandshakeResponse(WebSocketSession mediaSession, String payload) {
        try {
            MediaHandshakeResponse response =
                    objectMapper.readValue(payload, MediaHandshakeResponse.class);

            if (response.getStatusCode() == 0) {
                log.info("Media handshake successful");

                ClientReadyAckMessage ack = new ClientReadyAckMessage();
                ack.setMessageType(7);                    // CLIENT_READY_ACK
                ack.setRtmsStreamId(rtmsStreamId);

                String json = objectMapper.writeValueAsString(ack);

                // 🔥 CRITICAL: send ACK to SIGNALING session
                synchronized (signalingSession) {
                    if (signalingSession.isOpen()) {
                        signalingSession.sendMessage(new TextMessage(json));
                    }
                }

                log.info("CLIENT_READY_ACK sent to signaling WebSocket");

            } else {
                log.error("Media handshake failed: {}", response.getStatusCode());
                mediaSession.close();
            }

        } catch (Exception e) {
            log.error("Failed handling media handshake response", e);
        }
    }

    /**
     * 4️⃣ Transcript data (msg_type = 17)
     */
    private void handleTranscriptData(String payload) {
        try {
            TranscriptMessage transcript =
                    objectMapper.readValue(payload, TranscriptMessage.class);

            Map<String, Object> content = transcript.getContent();

            log.info("Transcript data : {}", content.toString());

            // Later:
            // save to DB, Kafka, webhook, etc.

        } catch (Exception e) {
            log.error("Failed processing transcript data", e);
        }
    }

    /**
     * 5️⃣ Keep-alive request → respond on MEDIA WS
     */
    private void handleKeepAliveRequest(WebSocketSession session, String payload) {
        try {
            KeepAliveRequest request =
                    objectMapper.readValue(payload, KeepAliveRequest.class);

            KeepAliveResponse response = new KeepAliveResponse();
            response.setMessageType(13);
            response.setTimestamp(request.getTimestamp());

            String json = objectMapper.writeValueAsString(response);

            synchronized (session) {
                if (session.isOpen()) {
                    session.sendMessage(new TextMessage(json));
                }
            }

            log.debug("Media keep-alive response sent");

        } catch (Exception e) {
            log.error("Failed handling keep-alive", e);
        }
    }

    /**
     * 6️⃣ Transport error
     */
    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) {
        log.error("Media WebSocket transport error", exception);
    }

    /**
     * 7️⃣ Connection closed
     */
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        log.warn("Media WebSocket closed: {}", status);
    }
}
