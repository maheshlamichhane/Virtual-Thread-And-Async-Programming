package com.vinsguru.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class CommonUtils {

    private static final Logger logger = LoggerFactory.getLogger(CommonUtils.class);

    public static void sleep(String name,Duration duration) {
        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            logger.info("{} is cancelled",name);
            throw new RuntimeException(e);
        }
    }

    public static long timer(Runnable runnable){
        var start = System.currentTimeMillis();
        runnable.run();
        var end = System.currentTimeMillis();
        return (end -start);
    }
}
