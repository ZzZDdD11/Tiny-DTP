
package com.example.tinydtp;

import com.example.tinydtp.DTP.DynamicThreadPool;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

@SpringBootTest
class TinyDtpApplicationTests {

    @Test
    void contextLoads() {
    }
    @Test
    void textThreadPool(){
        // 1. 初始化一个动态线程池 (核心2, 最大5)
        DynamicThreadPool myPool = new DynamicThreadPool(
                "order-service-pool",
                2,
                5,
                60,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(10)
        );

        // 2. 模拟收到线上变更指令，调大线程池 (核心10, 最大10)
        System.out.println("======= 收到线上变更指令，调大线程池！ =======\n");
        myPool.updatePoolSize(10, 10);

    }

}
