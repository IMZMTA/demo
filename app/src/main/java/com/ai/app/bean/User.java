package com.ai.app.bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class User {
    public User(){
        System.out.println("User Bean Created : " + this.hashCode());
    }

    @PostConstruct
    public void init(){
        System.out.println("User bean Constructed : " + this.hashCode());
    }

    @PreDestroy
    public void destroy(){
        System.out.println("User bean destroy : " + this.hashCode());
    }
}
