package com.backend.ecom_backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ecom")
public class HomeController {

    @GetMapping("/home")
    public String getHome(){
        return "Hi";
    }
}
