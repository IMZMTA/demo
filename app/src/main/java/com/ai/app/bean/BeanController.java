package com.ai.app.bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bean")
public class BeanController {

    @Autowired
    User user;

    @Autowired()
    Employee employee;

    public BeanController(){
        System.out.println("Bean Controller bean created :" + this.hashCode());
    }

    @GetMapping("/user")
    public ResponseEntity<String> userBean(HttpServletRequest request){
        employee.ping();
        return ResponseEntity.ok("Request URI: " + request.getRequestURI() + " --> User bean called : user :" + user.hashCode() + ", employee :" + employee.hashCode() + ", bean :" + this.hashCode());
    }

    @GetMapping("/employee")
    public ResponseEntity<String> employeeBean(HttpServletRequest request){
        employee.ping();
        return ResponseEntity.ok("Request URI: " + request.getRequestURI() + " --> Employee bean called : user :" + user.hashCode() + ", employee :" + employee.hashCode() + ", bean :" + this.hashCode());
    }

    @GetMapping("/session")
    public ResponseEntity<String> session(HttpServletRequest request){
        request.getSession().invalidate();
        return ResponseEntity.ok("Request URI: " + request.getRequestURI() + " --> Employee bean called : user :" + user.hashCode() + ", employee :" + employee.hashCode() + ", bean :" + this.hashCode());
    }

    @PostConstruct
    public void init(){
        System.out.println("\n{ Bean bean Constructed : " + this.hashCode() + ",\n  Bean user :" + user.hashCode() + ",\n  Bean employee :" + employee.hashCode() + ",\n  Emp user : " + "employee.user.hashCode()" + " }");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("\n{ Bean bean Destroy : " + this.hashCode() + ",\n  Bean user :" + user.hashCode() + ",\n  Bean employee :" + employee.hashCode() + ",\n  Emp user : " + employee.user.hashCode() + " }");
    }

}
