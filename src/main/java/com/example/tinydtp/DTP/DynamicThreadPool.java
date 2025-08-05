package com.example.tinydtp.DTP;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * 动态线程池核心类
 * 包装一个原生 ThreadPoolExecutor，并提供统一的更新方法。
 */
public class DynamicThreadPool {
    private final ThreadPoolExecutor executor;
    private final String threadPoolId;

    // 为简化，拒绝策略先写死为 CallerRunsPolicy
    public DynamicThreadPool(String threadPoolId,int corePoolSize, int maxPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue ){
        this.threadPoolId = threadPoolId;
        this.executor = new ThreadPoolExecutor(corePoolSize,maxPoolSize, keepAliveTime,unit, workQueue, new ThreadPoolExecutor.CallerRunsPolicy());
    }

    /**
     * 核心动态调整方式
     * @param corePoolSize
     * @param maxPoolSize
     */
    public void updatePoolSize(int corePoolSize, int maxPoolSize){
        System.out.printf("线程池 [%s] -> 开始更新参数，旧参数：core=%d, max=%d%n",
                this.threadPoolId, this.executor.getCorePoolSize(), this.executor.getMaximumPoolSize());
        this.executor.setMaximumPoolSize(maxPoolSize);
        this.executor.setCorePoolSize(corePoolSize);

        System.out.printf("线程池 [%s] -> 更新完成，新参数：core=%d, max=%d%n",
                this.threadPoolId, this.executor.getCorePoolSize(), this.executor.getMaximumPoolSize());
    }

    public ThreadPoolExecutor getExecutor() {
        return this.executor;
    }

    public void execute(Runnable command) {
        executor.execute(command);
    }

    public void shutdown() {
        executor.shutdown();
    }


}
