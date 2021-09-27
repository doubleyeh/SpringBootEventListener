package com.example.demo.schedule;

import com.example.demo.mq.TestProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDateTime;

@Configuration
@EnableScheduling
public class TestTask {

    @Autowired
    private TestProducer producer;

    //@Scheduled(cron = "0/5 * * * * ?")
    private void test1(){
        //System.out.println("执行任务:" + LocalDateTime.now());
        //producer.send();
    }
}
