package com.hilfritz.springboot.Sample.rest;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    @RequestMapping("/test")
    public String test(){
        return "TEST";
    }

    /**
     * can be accessed via url: <URL>:<PORT>/echo?name=<MESSAGE>
     * @param name
     * @return
     */
    @RequestMapping("/echo")
    public String echo(@RequestParam(name = "name", defaultValue = "default value, replace me") String name){
        return "echo>>> "+name;
    }
}
