package com.example.samp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldControl {
    @GetMapping("/hello")
    String sayHello(){
        return "wow!";
    }

}
