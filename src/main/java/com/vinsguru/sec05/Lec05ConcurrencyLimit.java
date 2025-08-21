package com.vinsguru.sec05;

import com.vinsguru.sec05.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lec05ConcurrencyLimit {

    private static final Logger log = LoggerFactory.getLogger(Lec05ConcurrencyLimit.class);


    public static void main(String[] args) {
        var factory = Thread.ofVirtual().name("vins",1).factory();
        execute(Executors.newFixedThreadPool(3,factory),20);
    }
    private static void execute(ExecutorService executorService, int taskCount){
        try(executorService){
            for(int i=0; i<=taskCount; i++){
                int j = i;
                executorService.submit(() -> printProductInfo(j));
            }
            log.info("submitted");
        }
        catch (Exception e){}
    }

    private static void printProductInfo(int id){
        log.info("{} => {}",id, Client.getProduct(id));
    }
}
