package com.can;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@SpringBootApplication
public class GameStoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(GameStoreApplication.class, args);
    }
}
