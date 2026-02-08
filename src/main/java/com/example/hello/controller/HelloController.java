package com.example.hello.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

	@GetMapping("/hello")
    public String hello() {
        System.out.println("### ROOT 호출 ###");
        return "hello";
    }
}