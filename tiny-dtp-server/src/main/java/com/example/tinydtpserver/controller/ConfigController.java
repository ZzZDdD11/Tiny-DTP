package com.example.tinydtpserver.controller;

import com.example.tinydtpserver.model.ThreadPoolConfig;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
public class ConfigController {
    // 使用 ConcurrentHashMap 模拟数据库来存储配置
    private static final Map<String, ThreadPoolConfig> CONFIG_STORE = new ConcurrentHashMap<>();

    // 预置一条默认配置，方便客户端启动时获取
    static {
        ThreadPoolConfig defaultConfig = new ThreadPoolConfig();
        defaultConfig.setThreadPoolId("order-service-pool");
        defaultConfig.setCorePoolSize(2);
        defaultConfig.setMaximumPoolSize(5);
        CONFIG_STORE.put("order-service-pool", defaultConfig);
    }

    @GetMapping("/config/{threadPoolId}")
    public ThreadPoolConfig getConfig(@PathVariable String threadPoolId){
        System.out.println("收到查询请求: " + threadPoolId);
        return CONFIG_STORE.get(threadPoolId);
    }

    // POST 接口：更新配置
    @PostMapping("/config/update")
    public String updateConfig(@RequestBody ThreadPoolConfig config) {
        System.out.println("收到更新请求: " + config);
        CONFIG_STORE.put(config.getThreadPoolId(), config);
        return "配置更新成功 for " + config.getThreadPoolId();
    }
}
