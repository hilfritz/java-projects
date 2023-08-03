package com.hilfritz.springboot.Sample.rest;


import org.springframework.web.bind.annotation.RequestMapping;

@org.springframework.web.bind.annotation.RestController
public class RestController {

    @RequestMapping("/")
    public String index(){
        return "You are at index";
    }
    @RequestMapping("/helloworld")
    public String helloWorld(){
        return "Hello world";
    }
}
