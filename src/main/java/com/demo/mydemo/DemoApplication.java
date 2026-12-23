package com.demo.mydemo;

import com.demo.mydemo.Application.Service.Service;
import com.demo.mydemo.Infrastructure.repository.interfaces.IUserRepository;
import com.demo.mydemo.domain.entitties.Address;
import com.demo.mydemo.domain.entitties.Tags;
import com.demo.mydemo.domain.entitties.User;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
        var service =  context.getBean(Service.class);
        service.GetProducts();
    }
}
