package com.telusko.simplewebApp.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class LoginController {
    @RequestMapping("/login")
        public String login(){
            return "This is Login page  where you should have your email id and password for login purpose";
        }
    }
