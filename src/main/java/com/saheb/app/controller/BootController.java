package com.saheb.app.controller;

import com.saheb.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class BootController {
    @Autowired
    UserService service;
    public void boot() {
        System.out.println("Boot Controller Called ");
        System.out.println("Calling Service");
        service.callUsers();
    }
}
