package com.ai.app.bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class Employee {

    @Autowired
    User user;

    public Employee(){
        System.out.println("Employee Bean Created : " + this.hashCode());
    }

    @PostConstruct
    public void init(){
        System.out.println("Employee bean Constructed : " + this.hashCode() + " user : " + user.hashCode());
    }

    @PreDestroy
    public void destroy(){
        System.out.println("Employee bean destroy : " + this.hashCode() + " user : " + user.hashCode());
    }

    public void ping() {
    }
}
