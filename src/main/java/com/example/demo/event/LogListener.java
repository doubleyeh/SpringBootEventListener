package com.example.demo.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class LogListener {
    /**
     * 注册监听实现方法
     *
     * @param event
     */
    @EventListener
    public void register(LogEvent event) {
        Map<String, Object> source = (Map<String, Object>) event.getSource();

        System.out.println("执行返回结果:" + source.get("result"));
        System.out.println("日志记录:" + source.get("log"));
    }
}
