package com.example.Producer.controller;

import com.example.Producer.service.kafkaProducerService;
import com.example.Producer.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class kafkaProducerController {

    @Autowired
    private kafkaProducerService kafkaProducerService;
    @PostMapping("/produce" )
    ResponseEntity<String> produceMessage(@RequestBody Employee emp) {
        this.kafkaProducerService.publishToTopic(emp);
        return ResponseEntity.ok("Kafka Producer is running...");
    }
}
