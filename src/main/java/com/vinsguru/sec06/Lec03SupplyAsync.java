package com.vinsguru.sec06;


import com.vinsguru.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

public class Lec03SupplyAsync {

    private static final Logger logger = LoggerFactory.getLogger(Lec03SupplyAsync.class);

    public static void main(String[] args) {
        logger.info("main starts");
        var cf = slowTask();
        cf.thenAccept(v -> logger.info("value={}",v));
        logger.info("main ends");
        CommonUtils.sleep("test",Duration.ofSeconds(2));
    }

    private static CompletableFuture<String> slowTask(){
        logger.info("method starts");
        var cf = CompletableFuture.supplyAsync(() -> {
            CommonUtils.sleep("test2",Duration.ofSeconds(1));
            return "hi";
        });
        logger.info("method ends");
        return cf;
    }
}
