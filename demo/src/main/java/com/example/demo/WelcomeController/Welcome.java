package com.example.demo.WelcomeController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class Welcome {
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Spring Boot Develepment";
    }

    @GetMapping("/name and self introduction")
    public String Getnameandselfintroduction() {
        return "My name is Sana. I am a software developer with experience in Java and Spring Boot. I enjoy building web applications and learning new technologies.";
    }
}

