package com.rtz.rbmq.controller;

import com.rtz.rbmq.dto.User;
import com.rtz.rbmq.publisher.RabbitMqJsonProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 《CUSTOM JSON#1》
 */
@RestController
@RequestMapping("/api/v1")
public class MessageJsonController {
    private RabbitMqJsonProducer producer;
    public MessageJsonController(RabbitMqJsonProducer producer) {
        this.producer = producer;
    }
    @PostMapping("/publish")
    public ResponseEntity<String> sendJsonMessage(@RequestBody  User user){
        producer.sendMessage(user);
        return ResponseEntity.ok("Json message sent to RabbitMQ ...");
    }
}
