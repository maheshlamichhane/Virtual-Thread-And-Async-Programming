package com.vinsguru.sec01;

import java.util.concurrent.CountDownLatch;

public class InboundOutboundTaskDemo {

    private static final int Max_PLATFORM = 10;
    private static final int MAX_VIRTUAL = 20;

    public static void main(String[] args) throws InterruptedException {
        virtualThreadDemo();
    }


    private static void platformThreadDemo(){
        for(int i=0;i<Max_PLATFORM;i++){
            int j = i;
            Thread thread = new Thread(()-> Task.ioIntensive(j));
            thread.start();
        }
    }


    private static void platformThreadDemo2(){
       var builder =  Thread.ofPlatform().name("vins",1);
        for(int i=0;i<Max_PLATFORM;i++){
            int j = i;
            Thread thread = builder.unstarted(() -> Task.ioIntensive(j));
            thread.start();
        }
    }

    /*
        To create platform daemon thread using ThreadBuilder
     */
    private static void platformThreadDemo3() throws InterruptedException {
        var latch = new CountDownLatch((Max_PLATFORM));
        var builder =  Thread.ofPlatform().daemon().name("vins",1);
        for(int i=0;i<Max_PLATFORM;i++){
            int j = i;
            Thread thread = builder.unstarted(() -> {
                Task.ioIntensive(j);
                latch.countDown();
            });
            thread.start();
        }
        latch.await();
    }

    /*
        To create virtual thread using Thread.Builder
        - virtual threads are daemon by default
        - virtual thread do not have any default name
     */
    private static void virtualThreadDemo() throws InterruptedException {
        var latch = new CountDownLatch((MAX_VIRTUAL));
        var builder =  Thread.ofVirtual().name("vins-",1);
        for(int i=0;i<MAX_VIRTUAL;i++){
            int j = i;
            Thread thread = builder.unstarted(() -> {
                Task.ioIntensive(j);
                latch.countDown();
            });
            thread.start();
        }

        latch.await();
    }
}
