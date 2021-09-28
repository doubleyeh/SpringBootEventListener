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

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping(value = "order")
public class OrderApi {
    private final OrderRepository orderRepository;

    private final StringRedisTemplate stringRedisTemplate;

    private final RabbitTemplate rabbitTemplate;

    //https://www.cnblogs.com/ludangxin/p/15145779.html
    @LogAnnotation
    @PostMapping(value = "/buy/{userName}")
    public ResponseEntity<Object> buy(@PathVariable String userName) {
        // 获取到当前库存
        String buyBefore = stringRedisTemplate.opsForValue().get(Stock.REDIS_STOCK_KEY);
        if (Objects.isNull(buyBefore)) {
            log.error("未找到\"{}\"的库存信息~", Stock.REDIS_STOCK_KEY);
            return ResponseEntity.ok("暂未上架～");
        }
        long buyBeforeL = Long.parseLong(buyBefore);
        if (buyBeforeL > 0) {
            if(stringRedisTemplate.opsForSet().isMember("buy_users", userName)){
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

    @GetMapping(value = "list")
    public List<Order> getList() {
        List<Order> list = orderRepository.findAll();
        return list;
    }
}
