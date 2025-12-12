package com.example.parkinglot.config;

import com.example.parkinglot.service.ParkingLotService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ParkingLotConfig {

    @Bean
    public ParkingLotService parkingLotService() {
        return ParkingLotService.getInstance(); // singleton instance
    }
}
