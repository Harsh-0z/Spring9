package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.time.LocalDate;

@Configuration
@ComponentScan(basePackages = "com.beans")
public class AppConfig {

    @Bean(name = "ld")
    @Scope("singleton")
    public LocalDate returnDate() {
        return LocalDate.now();
    }


}
