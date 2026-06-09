package com.example.classroom;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.classroom.mapper")
public class ClassroomResourceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ClassroomResourceApplication.class, args);
    }
}
