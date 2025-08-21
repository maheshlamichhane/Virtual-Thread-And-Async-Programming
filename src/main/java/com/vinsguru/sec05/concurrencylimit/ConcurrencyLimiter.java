package com.vinsguru.sec05.concurrencylimit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Queue;
import java.util.concurrent.*;

public class ConcurrencyLimiter implements AutoCloseable {

    private static final Logger log = LoggerFactory.getLogger(ConcurrencyLimiter.class);

    private final ExecutorService executor;
    private final Semaphore semaphore;
    private final Queue<Callable> queue;

    public ConcurrencyLimiter(ExecutorService executor,Semaphore semaphore){
        this.executor = executor;
        this.semaphore = semaphore;
        this.queue = new ConcurrentLinkedQueue<>();
    }

    public <T> Future<T> submit(Callable<T> callable){
        this.queue.add(callable);
        return executor.submit(() -> executeTask());
    }

    public <T> T executeTask(){
        try {
            semaphore.acquire();
            return (T) this.queue.poll().call();
        }
        catch (Exception e){
            log.error("error",e);
        }
        finally {
            semaphore.release();
        }
        return null;
    }

    @Override
    public void close() {
        this.executor.close();
    }
}
