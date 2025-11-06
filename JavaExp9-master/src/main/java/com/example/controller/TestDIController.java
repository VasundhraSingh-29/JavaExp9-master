package com.example.controller;

import com.example.di.StudentDI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestDIController {

    @Autowired
    private StudentDI studentDI;

    @GetMapping("/test/di")
    public String testDI() {
        return studentDI.display();
    }
}
