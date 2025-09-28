package com.example.demoproject;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloService {

    @RequestMapping(value = "/Hello",method = RequestMethod.GET)
    public String sayHello() {
        return "Hello World sai";
    }

    @RequestMapping(value = "/user/{id}",method = RequestMethod.PUT)
    public String getSpecificUser(@PathVariable("id") String id) {
        return "Hello World "+id;
    }
}
