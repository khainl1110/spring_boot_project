package com.khainl.AccountManagement.ui.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/account")
public class AccountController {
    @GetMapping("/status/check")
    public String getMethodName() {
        return "working";
    }
    
    
}
