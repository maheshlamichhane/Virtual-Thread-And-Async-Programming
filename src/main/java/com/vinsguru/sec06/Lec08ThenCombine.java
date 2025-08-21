package com.vinsguru.sec06;

import com.vinsguru.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

public class Lec08ThenCombine {

    private static final Logger log = LoggerFactory.getLogger(Lec07AnyOf.class);

    record Airfare(String airline,int amount){

    }

    public static void main(String[] args) {
        try(var executer = Executors.newCachedThreadPool()){
            var cf1 = getDeltaAirfare(executer);
            var cf2 = getFrontierAirfare(executer);

           var bestDeals = cf1.thenCombine(cf2,(a,b) -> a.amount <= b.amount ? a : b)
                            .thenApply(af -> new Airfare(af.airline(), (int) (af.amount()*0.9))).join();

            log.info("best deal={}", bestDeals);
        }
    }

    private static CompletableFuture<Airfare> getDeltaAirfare(ExecutorService executer){
        return CompletableFuture.supplyAsync(() -> {
            var random = ThreadLocalRandom.current().nextInt(100,1000);
            CommonUtils.sleep("test",Duration.ofMillis(random));
            return new Airfare("delta",random);
        },executer);
    }

    private static CompletableFuture<Airfare> getFrontierAirfare(ExecutorService executer){
        return CompletableFuture.supplyAsync(() -> {
            var random = ThreadLocalRandom.current().nextInt(100,1000);
            CommonUtils.sleep("test",Duration.ofMillis(random));
            return new Airfare("frontier",random);
        },executer);
    }

}
