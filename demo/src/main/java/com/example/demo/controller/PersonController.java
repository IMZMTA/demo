package com.example.demo.controller;

import java.util.List;
import java.util.ArrayList;
import com.example.demo.entity.Person;
import com.example.demo.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/person")
public class PersonController {
    @GetMapping("/get")
    public ResponseEntity<ApiResponse<List<Person>>> getPerson(){
        List<Person> person = new ArrayList<>(List.of(new Person("Shaad", 1L, 10)));
        return ResponseEntity.ok(new ApiResponse<>(HttpStatus.OK,"Api Response Successful",person, null));
    }
}
