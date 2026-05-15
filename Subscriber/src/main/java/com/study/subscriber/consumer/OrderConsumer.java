package com.study.subscriber.consumer;

import com.study.subscriber.dto.Order;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class OrderConsumer {

    @Bean
    public Consumer<Order> processOrder() {

        return order -> {

            System.out.println("========= ORDER RECEIVED =========");
            System.out.println("Order Id: " + order.getId());
            System.out.println("Product: " + order.getProductName());
            System.out.println("Price: " + order.getPrice());

        };
    }
}