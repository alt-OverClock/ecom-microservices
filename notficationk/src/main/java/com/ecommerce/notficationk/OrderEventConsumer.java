package com.ecommerce.notficationk;


import com.ecommerce.notficationk.payload.OrderCreatedEvent;
import com.ecommerce.notficationk.payload.OrderStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

@Service
@Slf4j
public class OrderEventConsumer {



//    @RabbitListener(queues = "${rabbitmq.queue.name}")
//    public void handleOrderEvent(OrderCreatedEvent orderEvent){
//        System.out.println("Received Order Event"+ orderEvent);
//        Long orderId = Long.parseLong(orderEvent.getOrderId().toString());
//        OrderStatus orderStatus = orderEvent.getStatus() ;

    @Bean
    public Consumer<OrderCreatedEvent> orderCreated() {
        return event -> {
            log.info("Received order created event for order: {}", event.getOrderId());
            log.info("Received order created event for user id: {}", event.getUserId());
        };

    }
    }
