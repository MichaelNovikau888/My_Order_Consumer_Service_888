### 3. Создай структуру проекта:
  ```
  order-consumer-service/
  └── src/main/java/com/example/orderconsumer/
  ├── OrderConsumerApplication.java
  ├── config/
  │   └── KafkaConsumerConfig.java
  ├── model/
  │   ├── Order.java
  │   ├── OrderEntity.java
  │   └── OrderStatus.java
  ├── listener/
  │   └── OrderKafkaListener.java
  └── repository/
  └── OrderRepository.java

