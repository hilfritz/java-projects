package com.rtz.server.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class MyRestController {
    private static final Logger log = LoggerFactory.getLogger(MyRestController.class);

    public MyRestController() {
    }
    @GetMapping("/hi")
    public ResponseEntity<String> hi(){
        return ResponseEntity.ok("Hi ...");
    }

    @GetMapping("/")
    public ResponseEntity<String> index(){
        return ResponseEntity.ok("Welcome ...");
    }
}
