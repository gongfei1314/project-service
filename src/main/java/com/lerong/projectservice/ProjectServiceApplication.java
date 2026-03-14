package com.lerong.projectservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Project Service Application
 * Project Management Microservice
 *
 * @author Claude Code
 * @version 1.0
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ProjectServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectServiceApplication.class, args);
        System.out.println("========================================");
        System.out.println("Project Service Started Successfully!");
        System.out.println("Service Port: 8084");
        System.out.println("========================================");
    }
}
