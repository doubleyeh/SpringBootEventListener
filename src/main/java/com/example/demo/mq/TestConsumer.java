package com.example.demo.mq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * @see:https://www.jianshu.com/p/2e6280ab2bc9
 */
@Slf4j
@Component
@RabbitListener(queues = "queueName", concurrency = "1")
public class TestConsumer {

    @RabbitHandler
    public void process(String data) {
        System.out.println("消费" + data);
    }
}
