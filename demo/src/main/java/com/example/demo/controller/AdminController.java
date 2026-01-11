package com.example.demo.controller;

import com.example.demo.entity.Person;
import com.example.demo.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @GetMapping("/get")
    public ResponseEntity<ApiResponse<List<Person>>> getAdmin(){
        List<Person> person = new ArrayList<>(List.of(new Person("Admin Shaad", 1L, 10)));
        return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK,"Api Response Successful",person, null));
    }
}
