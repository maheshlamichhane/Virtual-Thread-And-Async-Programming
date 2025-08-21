package com.vinsguru.sec07;

import com.vinsguru.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.ThreadLocalRandom;

public class Lec04SuccessOrFailure {

    private static final Logger log = LoggerFactory.getLogger(Lec04SuccessOrFailure.class);

    public static void main(String[] args) {

        try(var taskScope = new StructuredTaskScope<>()){
            var subTask1 = taskScope.fork(() -> getDeltaAirfare());
            var subTask2 = taskScope.fork(() -> getFrontierAirfare());

//            taskScope.join();
            taskScope.join();

            log.info("subtask1 status: {}",subTask1.state());
            log.info("subtask2 status: {}",subTask2.state());

            log.info("subtask1 result: {}",subTask1.get());
            log.info("subtask2 result: {}",subTask2.get());

        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    private static String getDeltaAirfare(){
        var random = ThreadLocalRandom.current().nextInt(100,1000);
        log.info("delta:{}",random);
        CommonUtils.sleep("delta",Duration.ofSeconds(1));
        return "Delta-$"+random;
    }

    private static String getFrontierAirfare(){
        var random = ThreadLocalRandom.current().nextInt(100,1000);
        log.info("frontier:{}",random);
        CommonUtils.sleep("frontier",Duration.ofSeconds(2));
        return "Frontier-$"+random;
    }

    private static String failingTask(){
        throw new RuntimeException("oops");
    }
}
