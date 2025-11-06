package com.example.config;

import com.example.di.Course;
import com.example.di.StudentDI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Course course() {
        return new Course();
    }

    @Bean
    public StudentDI studentDI() {
        return new StudentDI(course());
    }
}
