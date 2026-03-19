package com.saheb.app.repo;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepo {

    public void saveUser() {
        System.out.println("User Repo saved ");
    }
}
