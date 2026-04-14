package com.expense.tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 个人支出追踪器应用主启动类
 * Spring Boot 应用的入口点，负责启动整个应用
 */
@SpringBootApplication
public class ExpenseTrackerApplication {
    
    /**
     * 应用程序入口方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 启动 Spring Boot 应用
        SpringApplication.run(ExpenseTrackerApplication.class, args);
    }
}