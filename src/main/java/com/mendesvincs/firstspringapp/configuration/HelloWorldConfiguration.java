package com.mendesvincs.firstspringapp.configuration;

import com.mendesvincs.firstspringapp.model.SDKAWS;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HelloWorldConfiguration {

    @Bean
    public SDKAWS sdkaws() {
        return new SDKAWS();
    }
}
