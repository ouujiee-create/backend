package com.example.dormitory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.example.dormitory.entity")
@EnableJpaRepositories("com.example.dormitory.repository")
public class BreakdownApplication {

    public static void main(String[] args) {
        SpringApplication.run(BreakdownApplication.class, args);
    }

}