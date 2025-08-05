package com.example.tinydtpserver.model;

import lombok.Data;

@Data
public class ThreadPoolConfig {
    private String threadPoolId;
    private int corePoolSize;
    private int maximumPoolSize;
}
