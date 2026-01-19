package com.example.part2day2.controller;

import com.example.part2day2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class home {
    @GetMapping("/")
    public StudentModel getStudent(){
        StudentModel student = new StudentModel(1, "Ayush", "ayush@gmail.com");
        return student;
    }
}
