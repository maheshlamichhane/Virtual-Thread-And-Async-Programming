package com.vinsguru.sec05;

import com.vinsguru.sec05.concurrencylimit.ConcurrencyLimiter;
import com.vinsguru.sec05.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class Lec05ConcurrencyLimitWithSemaphore {

    private static final Logger log = LoggerFactory.getLogger(Lec05ConcurrencyLimitWithSemaphore.class);


    public static void main(String[] args) {

        var limiter = new ConcurrencyLimiter(Executors.newVirtualThreadPerTaskExecutor(),new Semaphore(1));
        execute(limiter,20);
    }


    private static void execute(ConcurrencyLimiter concurrencyLimiter, int taskCount){
        try(concurrencyLimiter){
            for(int i=1; i<=taskCount; i++){
                int j = i;
                concurrencyLimiter.submit(() -> printProductInfo(j));
            }
            log.info("submitted");
        }
        catch (Exception e){}
    }

    private static String printProductInfo(int id){
        var product = Client.getProduct(id);
        log.info("{} => {}",id, Client.getProduct(id));
        return product;
    }
}
