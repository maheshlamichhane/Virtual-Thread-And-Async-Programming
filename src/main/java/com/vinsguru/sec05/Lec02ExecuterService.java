package com.vinsguru.sec05;

import com.vinsguru.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lec02ExecuterService {

    private static final Logger log = LoggerFactory.getLogger(Lec02ExecuterService.class);
    public static void main(String[] args){
//        execute(Executors.newSingleThreadExecutor(),3);
//        execute(Executors.newFixedThreadPool(5),20);
//        execute(Executors.newCachedThreadPool(),200);
//        execute(Executors.newVirtualThreadPerTaskExecutor(),20000);
        scheduled();

    }

    private static void scheduled(){
        try(var executerService = Executors.newSingleThreadScheduledExecutor()){

            executerService.scheduleAtFixedRate(() -> {
                log.info("executing task");
            },0,1, TimeUnit.SECONDS);

            CommonUtils.sleep("test",Duration.ofSeconds(5));

        }
    }

    private static void execute(ExecutorService executorService,int taskCount){

        try(executorService){
            for(int i=0; i<=taskCount; i++){
                int j = i;
                executorService.submit(() -> ioTask(j));
            }
            log.info("submitted");
        }
        catch (Exception e){}
    }


    private static void ioTask(int i){
        log.info("Task started: {}. Thread Info {}",i,Thread.currentThread());
        CommonUtils.sleep("test",Duration.ofSeconds(5));
        log.info("Task ended: {}. Thread Info {}",i,Thread.currentThread());
    }
}
