package com.example.demo.event;

import com.example.demo.entity.User;
import org.springframework.context.ApplicationEvent;

public class LogEvent extends ApplicationEvent {

    public LogEvent(Object source) {
        super(source);
    }
}
