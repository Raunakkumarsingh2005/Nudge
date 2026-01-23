package com.nudge.securityservice.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class KafkaService {

    private Logger logger = LoggerFactory.getLogger(KafkaService.class);

    @Autowired
    private KafkaTemplate<String, Map> kafkaTemplate;

    public boolean sendNewUserDetails(Map<String, Object> message) {
        this.kafkaTemplate.send(Constants.NEW_USER_DATA, message);
        logger.info("message sent to topic: " + Constants.NEW_USER_DATA);
        return true;
    }

}
