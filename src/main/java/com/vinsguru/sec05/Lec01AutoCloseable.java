package com.vinsguru.sec05;

import com.vinsguru.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class Lec01AutoCloseable {

    private static final Logger log = LoggerFactory.getLogger(Lec01AutoCloseable.class);

    public static void main(String[] args) {
        try(var executerService = Executors.newSingleThreadExecutor()){
            executerService.submit(Lec01AutoCloseable::task);
            log.info("submitted");
//            executerService.shutdown();
        }
        catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    private static void task(){
        CommonUtils.sleep("test",Duration.ofSeconds(1));
        log.info("task executed");
    }


}
