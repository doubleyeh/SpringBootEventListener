package com.example.demo.api;

import com.example.demo.entity.Order;
import com.example.demo.entity.Stock;
import com.example.demo.event.LogAnnotation;
import com.example.demo.repository.OrderRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping(value = "order")
public class OrderApi {
    private final OrderRepository orderRepository;

    private final StringRedisTemplate stringRedisTemplate;

    private final RabbitTemplate rabbitTemplate;

    // 锁标识
    private static final String LOCK_KEY = "book_lock";

    //https://www.cnblogs.com/ludangxin/p/15145779.html
    @LogAnnotation
    @PostMapping(value = "/okBuy/{userName}")
    public ResponseEntity<Object> okBuy(@PathVariable String userName) {
        String clientId = UUID.randomUUID().toString();
        /*
         * 给redis设置一个key，并设置过期时间防止死锁
         * setIfAbsent（setnx）：当key不存在时才设置值
         * flag=true：值设置成功（获取锁） flag=false：设置值失败（获取锁失败）
         */
        Boolean flag = stringRedisTemplate.opsForValue().setIfAbsent(LOCK_KEY, clientId, 30, TimeUnit.SECONDS);
        try {
            if (Objects.nonNull(flag) && flag) {
                return this.buyIphon13(userName);
            } else {
                log.error("获取锁失败～");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 防止误删锁
            if (clientId.equals(stringRedisTemplate.opsForValue().get(LOCK_KEY))) {
                stringRedisTemplate.delete(LOCK_KEY);
            }
        }
        return ResponseEntity.badRequest().body("系统错误～");
    }


    @LogAnnotation
    @PostMapping(value = "/buy/{userName}")
    public ResponseEntity<Object> buy(@PathVariable String userName) {
        return this.buyIphon13(userName);
    }

    @GetMapping(value = "list")
    public List<Order> getList() {
        List<Order> list = orderRepository.findAll();
        return list;
    }

    private ResponseEntity<Object> buyIphon13(String userName) {
        // 获取到当前库存
        String buyBefore = stringRedisTemplate.opsForValue().get(Stock.REDIS_STOCK_KEY);
        if (Objects.isNull(buyBefore)) {
            log.error("未找到\"{}\"的库存信息~", Stock.REDIS_STOCK_KEY);
            return ResponseEntity.ok("暂未上架～");
        }
        long buyBeforeL = Long.parseLong(buyBefore);
        if (buyBeforeL > 0) {
            if (stringRedisTemplate.opsForSet().isMember("buy_users", userName)) {
                return ResponseEntity.badRequest().body("您已购买");
            }

            Order order = new Order();
            order.setName("IPHONE13");
            order.setNum(1);
            order.setUserName(userName);
            order.setStockId(0L);
            orderRepository.save(order);

            // 对库存进行-1操作
            Long buyAfter = stringRedisTemplate.opsForValue().decrement(Stock.REDIS_STOCK_KEY);
            stringRedisTemplate.opsForSet().add("buy_users", userName);
            //rabbitmq去减数据库库存
            rabbitTemplate.convertAndSend("orderExchange", "routingKey", userName);
            log.info("剩余IPHONE13==={}", buyAfter);
            return ResponseEntity.ok("购买成功～");
        } else {
            log.info("库存不足～");
            return ResponseEntity.ok("库存不足～");
        }
    }
}
