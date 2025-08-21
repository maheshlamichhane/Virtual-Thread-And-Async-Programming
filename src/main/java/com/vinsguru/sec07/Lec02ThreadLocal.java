package com.vinsguru.sec07;

import com.vinsguru.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.UUID;

public class Lec02ThreadLocal {

    private static final Logger log = LoggerFactory.getLogger(Lec02ThreadLocal.class);
    private static final ThreadLocal<String> SESSION_TOKEN = new InheritableThreadLocal<>();

    public static void main(String[] args) {
       Thread.ofPlatform().start(() -> processIncomingRequest());
       Thread.ofPlatform().start(() -> processIncomingRequest());

        CommonUtils.sleep("test",Duration.ofSeconds(1));

    }

    private static void processIncomingRequest(){
        authenticate();
        controller();
    }

    private static void authenticate(){
        var token = UUID.randomUUID().toString();
        log.info("token:{}",token);
        SESSION_TOKEN.set(token);
    }

    private static void controller(){
        log.info("controller: {}",SESSION_TOKEN.get());
        service();
    }

    private static void service(){
        log.info("service: {}",SESSION_TOKEN.get());
        Thread.ofPlatform().start(() -> callExternalService());
    }

    private static void callExternalService(){
        log.info("preparing http request with token: {}",SESSION_TOKEN.get());
    }
}
