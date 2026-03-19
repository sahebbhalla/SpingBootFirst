package com.saheb.app.service;

import com.saheb.app.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;
    public void callUsers() {
        System.out.println("Service Called");
        userRepo.saveUser();
    }
}
