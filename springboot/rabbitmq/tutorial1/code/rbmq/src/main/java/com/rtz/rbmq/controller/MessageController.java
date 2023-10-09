package com.rtz.rbmq.controller;

import com.rtz.rbmq.ProcessMeasurement;
import com.rtz.rbmq.publisher.RabbitMqProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class MessageController {
    private static final Logger log = LoggerFactory.getLogger(MessageController.class);
    private RabbitMqProducer rabbitMqProducer;

    //@Autowired    - not required since 1 parameter only, Springboot will try to load/Autowire by default
    public MessageController(RabbitMqProducer rabbitMqProducer) {
        this.rabbitMqProducer = rabbitMqProducer;
    }
    //localhost:8080/api/v1/publish?message=hello
    @GetMapping("/publish")
    public ResponseEntity<String> sendMessage(@RequestParam("message") String message){
        rabbitMqProducer.sendMessage(message);

        return ResponseEntity.ok("Message sent to RabbitMQ ...");
    }


    @GetMapping("/")
    public ResponseEntity<String> index(){
        return ResponseEntity.ok("Welcome ...");
    }



}
