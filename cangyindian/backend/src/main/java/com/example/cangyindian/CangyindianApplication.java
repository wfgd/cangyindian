package com.example.cangyindian;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.cangyindian.mapper")
public class CangyindianApplication {

    public static void main(String[] args) {
        SpringApplication.run(CangyindianApplication.class, args);
    }
}