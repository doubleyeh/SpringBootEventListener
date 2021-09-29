package com.example.demo.schedule;

import com.example.demo.entity.Stock;
import com.example.demo.repository.StockRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;

import static com.example.demo.entity.Stock.REDIS_STOCK_KEY;

/**
 * 初始化 秒杀数据
 * 1清空redis缓存的购买用户
 * 2重新查询新库存至redis缓存
 */
@Slf4j
@Component
public class warmingUpSkillTask {

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;


    @PostConstruct
    public void init() {
        if(stringRedisTemplate.hasKey("buy_users")){
            System.out.println(stringRedisTemplate.delete("buy_users"));
        }

        Stock stock = stockRepository.getById(1001L);
        if (null != stock) {
            stringRedisTemplate.opsForValue().set(REDIS_STOCK_KEY, stock.getNum().toString());
        }
        log.info("初始化redis秒杀数据完成" + LocalDateTime.now());
    }
}
