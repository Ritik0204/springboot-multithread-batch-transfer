package com.example.demo.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class ThreadConfig {

    @Value("${app.thread.count}")
    private int configuredThreadCount;

    @Bean
    public ExecutorService executorService(){

        int threadCount = Math.max(configuredThreadCount, 2);

        System.out.println("Thread Pool Size: " + threadCount);

        return Executors.newFixedThreadPool(threadCount);
    }
}