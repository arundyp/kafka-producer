package com.example.Producer.config;

import com.example.Producer.constant.constant;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;

@Configurable
public class kafkaConfig {

    @Bean
    public NewTopic topicName() {
        return TopicBuilder.name(constant.TOPIC_Name).build();
    }
}
