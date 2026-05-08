package com.procedure.documentationtool;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DocumentationtoolApplication {

    public static void main(String[] args) {
        SpringApplication.run(DocumentationtoolApplication.class, args);
    }
}