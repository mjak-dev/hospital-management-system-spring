package com.example.session4practice;

import com.example.session4practice.controller.utilitties.AppConfiguration;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.print.StreamPrintService;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@SpringBootApplication
public class Session4PracticeApplication {

    public static void main(String[] args) {
        SpringApplication.run(Session4PracticeApplication.class, args);
    }

}
