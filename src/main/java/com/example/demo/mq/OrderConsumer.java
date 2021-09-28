package com.example.demo.mq;

import com.example.demo.entity.Stock;
import com.example.demo.repository.StockRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @see:https://www.jianshu.com/p/2e6280ab2bc9
 */
@Slf4j
@Component
@RabbitListener(queues = "orderQueue", concurrency = "1")
public class OrderConsumer {

    @Autowired
    private StockRepository stockRepository;


    @RabbitHandler
    public void process(String data) {
        log.info("购买用户"+data);
        if (null != data && data.length() != 0) {
            Stock stock = stockRepository.getById(1001L);
            if (null != stock && null != stock.getId()) {
                if (null == stock.getNum() || (stock.getNum() - 1) < 0){
                    log.error("超卖");
                    return;
                }
                stock.setNum(stock.getNum() - 1);
                stockRepository.save(stock);
                log.info("正常卖iphone------------data: {}", data);
            } else {
                log.error("未找到库存信息");
            }
        }
    }

}
