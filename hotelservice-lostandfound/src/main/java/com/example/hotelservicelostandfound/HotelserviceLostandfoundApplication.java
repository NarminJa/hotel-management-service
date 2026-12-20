package com.example.hotelservicelostandfound;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class HotelserviceLostandfoundApplication {

    public static void main(String[] args) {
        SpringApplication.run(HotelserviceLostandfoundApplication.class, args);
    }

}
