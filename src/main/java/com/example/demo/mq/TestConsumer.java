package com.example.demo.mq;

import com.example.demo.entity.Stock;
import com.example.demo.repository.StockRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

/**
 * @see:https://www.jianshu.com/p/2e6280ab2bc9
 */
@Slf4j
@Component
public class TestConsumer {

    @Lazy
    @Autowired
    private StockRepository stockRepository;

    @RabbitListener(queues = "queueName", concurrency = "10")
    public void process(String data) {
        if (null != data && data.length() != 0) {
            Stock stock = stockRepository.getById(1001L);
            if (null != stock) {
                if (null == stock.getNum() || (stock.getNum() - 1) < 0){
                    log.error("超卖");
                    return;
                }
                stock.setNum(stock.getNum() - 1);
                stockRepository.save(stock);
                log.info("正常卖iphone------------data: {}", data);
            } else {
                log.error("库存不存在");
            }
        }
    }
}
