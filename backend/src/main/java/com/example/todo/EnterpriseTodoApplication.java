package com.example.todo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.example.todo.mapper")
@SpringBootApplication
public class EnterpriseTodoApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnterpriseTodoApplication.class, args);
    }
}

