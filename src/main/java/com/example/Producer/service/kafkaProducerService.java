package com.example.Producer.service;


import com.example.Producer.constant.constant;
import com.example.Producer.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class kafkaProducerService {
    @Autowired
    KafkaTemplate<String, Object> kafkaTemplate;

    public String publishToTopic( Employee emp) {
        kafkaTemplate.send(constant.TOPIC_Name, emp);
        return "Published successfully";
    }
}
