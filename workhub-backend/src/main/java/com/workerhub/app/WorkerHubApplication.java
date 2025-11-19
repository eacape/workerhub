package com.workerhub.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * WorkerHub 主应用类
 */
@SpringBootApplication
@EnableCaching
@EnableAsync
public class WorkerHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(WorkerHubApplication.class, args);
        System.out.println("WorkerHub Backend is running...");
        System.out.println("API Docs: http://localhost:8080/swagger-ui.html");
    }
}
