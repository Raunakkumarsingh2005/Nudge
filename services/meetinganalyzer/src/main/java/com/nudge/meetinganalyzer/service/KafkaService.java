package com.nudge.meetinganalyzer.service;

import com.nudge.meetinganalyzer.dto.AiProcessingRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaService.class);

    @KafkaListener(topics = "meeting_analyzer_topic")
    public void listen(AiProcessingRequest request) {
        logger.info("received transcript from meeting_analyzer_topic");
    }
}
