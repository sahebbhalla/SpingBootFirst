package com.saheb.app;

import com.saheb.app.controller.BootController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootFirstApplication {

    public static void main(String[] args) {

        System.out.println("Application Started");
        ApplicationContext context =  SpringApplication.run(SpringBootFirstApplication.class, args);
       BootController booter =  context.getBean(BootController.class);
        booter.boot();
    }

}
