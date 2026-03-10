package com.apc.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.apc.admin", "com.apc.admin.controller", "com.apc.admin.config"})
public class AdminModuleApplication {
    public static void main(String[] args) {
        SpringApplication.run(AdminModuleApplication.class, args);
    }
}
