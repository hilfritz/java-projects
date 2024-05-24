package com.rtz.datetimeconverter.rest;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@org.springframework.web.bind.annotation.RestController
public class RestController {
    private static final Logger logger = LogManager.getLogger(RestController.class);
    @RequestMapping("/")
    public String index(){
        logger.info("You are at index");
        return "You are at index";
    }
    @RequestMapping("/helloworld")
    public String helloWorld(){
        logger.info("Hello world");
        return "Hello world";
    }
    @RequestMapping("/test")
    public String test(){
        logger.info("test");
        return "TEST";
    }

    /**
     * can be accessed via url: <URL>:<PORT>/echo?name=<MESSAGE>
     * @param name
     * @return
     */
    @RequestMapping("/echo")
    public String echo(@RequestParam(name = "name", defaultValue = "default value, replace me 'name'") String name){
        name = name + name + name + name + name + name + name + name + name + name;
        logger.info("echo: name: "+name);
        return "echo>>> "+name;
    }
}
