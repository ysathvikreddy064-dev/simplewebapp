package com.telusko.simplewebApp.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @RequestMapping("/")
    public String greet(){
        return " WELCOME TO MY WORLD!!!";
    }
    @RequestMapping("/about")
    public String about(){
        return "We are the Achievers";
    }
}
 