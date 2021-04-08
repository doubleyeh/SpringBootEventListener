package com.example.demo.api;

import com.example.demo.entity.User;
import com.example.demo.event.LogAnnotation;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "user")
public class UserApi {

    @LogAnnotation
    @PostMapping(value = "/register")
    public ResponseEntity<Object> register(@Validated User user){
        user.setId(System.currentTimeMillis()+"");
        System.out.println("UserApi->register执行完成");
        return ResponseEntity.ok(user);
    }
}
