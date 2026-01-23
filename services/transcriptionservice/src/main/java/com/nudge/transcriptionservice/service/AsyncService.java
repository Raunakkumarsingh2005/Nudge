package com.nudge.transcriptionservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.http.WebSocket;
import java.nio.charset.StandardCharsets;

@Component
public class AsyncService {

    private static final Logger log = LoggerFactory.getLogger(AsyncService.class);

    @Async
    public void establishWebSocketConnection(String meetingUuid, String rtmsStreamId, String serverUrl) {
        log.debug("establishWebSocketConnection called ");
    }

}
