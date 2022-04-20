package com.mok.scaffold.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true, securedEnabled = true)
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {
  @Override
  protected void configure(HttpSecurity http) throws Exception {
    http.csrf() // 跨站
        .disable() // 关闭跨站检测
        .authorizeRequests() // 验证策略
        .antMatchers("/sys/**")
        .permitAll()
        .anyRequest()
        .authenticated(); // 默认其它的请求都需要认证

    // 禁用缓存
    http.headers().cacheControl();
  }
}
