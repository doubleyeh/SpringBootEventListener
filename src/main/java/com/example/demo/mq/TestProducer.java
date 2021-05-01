package com.example.demo.mq;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@AllArgsConstructor
@Component
public class TestProducer {
    private final RabbitTemplate template;
    private final UserRepository userRepository;

    public void send() {
        //String data = "向mq发送数据" + LocalDateTime.now().toString();
        //template.convertAndSend("exchangeName", "routingKey", data);
        //log.info("send to mq:" + data);

        List<User> list = userRepository.findAll();
        for (User u : list) {
            template.convertAndSend("exchangeName", "routingKey", u.toString());
            log.info("send to mq:" + u.toString());
        }
    }
}
