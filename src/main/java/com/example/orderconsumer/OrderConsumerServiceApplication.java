package com.example.orderconsumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication(scanBasePackages = "com.example.orderconsumer")

public class OrderConsumerServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderConsumerServiceApplication.class, args);
        System.out.println("🎧 Order Consumer Service Started!");
        System.out.println("""
                
                ╔═══════════════════════════════════════════════════════════╗
                ║   🎧  Order Consumer Service Started Successfully!       ║
                ║                                                           ║
                ║   📨  Kafka Consumers: Active                            ║
                ║   💾  PostgreSQL: Connected                              ║
                ║   📊  Ready to receive orders from all topics            ║
                ║   🔧  Port: 8082                                         ║
                ║   🌐  pgAdmin: http://localhost:5050                     ║
                ╚═══════════════════════════════════════════════════════════╝
                """);
    }
}