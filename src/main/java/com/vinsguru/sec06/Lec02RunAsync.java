package com.vinsguru.sec06;

import com.vinsguru.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

public class Lec02RunAsync {

    private static final Logger logger = LoggerFactory.getLogger(Lec02RunAsync.class);

    public static void main(String[] args) {
        logger.info("main starts");
        runAsync().thenRunAsync(() -> logger.info("it is done"))
                        .exceptionally(ex -> {
                            logger.info("error- {}",ex.getMessage());
                            return null;
                        });
        logger.info("main ends");

        CommonUtils.sleep("test",Duration.ofSeconds(2));
    }

    private static CompletableFuture<Void> runAsync(){
        logger.info("method starts");
        var cf = CompletableFuture.runAsync(() -> {
            CommonUtils.sleep("test",Duration.ofSeconds(1));
            logger.info("task completed");
            throw new RuntimeException("exception occured");
        });
        logger.info("method ends");
        return cf;
    }
}
