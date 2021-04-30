package com.example.demo.api;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RequestMapping("rabbitmq")
@RestController
public class RabbitMQApi {
    // 这里用的是RabbitTemplate发消息，也可以用AmqpTemplate，推荐使用RabbitTemplate。
    private final RabbitTemplate rabbitTemplate;

    @GetMapping(value = "/helloRabbit")
    public String sendMQ(){
        for (int i = 0; i < 100; i++) {
            rabbitTemplate.convertAndSend("myExchange1", "routingKey1", "消费者多线程");
        }
        //https://blog.csdn.net/qq_32880973/article/details/98949458
        return "success";
    }

}
