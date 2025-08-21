package com.vinsguru.sec06;

import com.vinsguru.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

public class Lec07AnyOf {

    private static final Logger log = LoggerFactory.getLogger(Lec07AnyOf.class);
    public static void main(String[] args) {
    try(var executer = Executors.newCachedThreadPool()){
        var cf1 = getDeltaAirfare(executer);
        var cf2 = getFrontierAirfare(executer);

        log.info("airfare={}",CompletableFuture.anyOf(cf1,cf2).join());
    }
    }

    private static CompletableFuture<String> getDeltaAirfare(ExecutorService executer){
        return CompletableFuture.supplyAsync(() -> {
            var random = ThreadLocalRandom.current().nextInt(100,1000);
            CommonUtils.sleep("test",Duration.ofMillis(random));
            return "Delta-$"+random;
        },executer);
    }

    private static CompletableFuture<String> getFrontierAirfare(ExecutorService executer){
        return CompletableFuture.supplyAsync(() -> {
            var random = ThreadLocalRandom.current().nextInt(100,1000);
            CommonUtils.sleep("test",Duration.ofMillis(random));
            return "Fronttier-$"+random;
        },executer);
    }


}
