package com.example.session14_ex2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Session14Ex2Application {

    public static void main(String[] args) {
        SpringApplication.run(Session14Ex2Application.class, args);
    }

    @Bean
    public CommandLineRunner runTest(OrderService orderService) {
        return args -> {
            System.out.println("============= TEST CASE 1: ĐƠN HÀNG HỢP LỆ =============");
            orderService.cancelOrder(1L);

            System.out.println("\n============= TEST CASE 2: ĐƠN HÀNG LỖI SẢN PHẨM =============");
            orderService.cancelOrder(2L);

            System.out.println("\n============= HOÀN TẤT =============");
        };
    }
}