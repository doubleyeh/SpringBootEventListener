package com.example.demo.mq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * @see:https://www.jianshu.com/p/2e6280ab2bc9
 */
@Slf4j
@Component
public class TestConsumer {

    @RabbitListener(queues = "queueName", concurrency = "10")
    public void process(String data){
        log.info("消费------------data: {}",data);
    }
}
