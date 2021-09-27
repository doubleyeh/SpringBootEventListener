package com.example.demo.api;

import com.example.demo.entity.Stock;
import com.example.demo.repository.StockRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.example.demo.entity.Stock.REDIS_STOCK_KEY;

@AllArgsConstructor
@RestController
@RequestMapping(value = "stock")
public class StockApi {
    private final StockRepository stockRepository;
    private final StringRedisTemplate stringRedisTemplate;

    @PostMapping(value = "init")
    public ResponseEntity<Boolean> init() {
        if(!stringRedisTemplate.hasKey(REDIS_STOCK_KEY)){
            Stock stock = stockRepository.getById(1001L);
            if(null != stock){
                stringRedisTemplate.opsForValue().set(REDIS_STOCK_KEY, stock.getNum().toString());
            }
        }
        return ResponseEntity.ok(true);
    }

    @GetMapping(value = "list")
    public List<Stock> getList() {
        List<Stock> list = stockRepository.findAll();
        return list;
    }
}
