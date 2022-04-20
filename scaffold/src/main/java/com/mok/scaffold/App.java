package com.mok.scaffold;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaAuditing
@SpringBootApplication
@EntityScan(basePackages = {"com.mok.scaffold.modules"})
@EnableJpaRepositories(basePackages = {"com.mok.scaffold.modules"})
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

}
