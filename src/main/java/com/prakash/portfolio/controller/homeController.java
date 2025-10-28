package com.prakash.portfolio.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class homeController {

    @GetMapping ({"","/","/home"})
    public String showHomePage(){
        return "home";
    }
}
