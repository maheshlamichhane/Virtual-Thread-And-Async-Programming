package com.vinsguru.sec03;

import com.vinsguru.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Task {

    private static final Logger log = LoggerFactory.getLogger(Task.class);


    public static void cpuIntensive(int i){
        log.info("starting CPU tasks. Thread Info: {}", Thread.currentThread());
        var timeTaken = CommonUtils.timer(() -> findFib(i));
        log.info("ending CPU task. time taken: {} ms", timeTaken);
    }
    public static long findFib(long input){
        if(input < 2)
            return input;
        return findFib(input-1) + findFib(input-2);
    }

}
