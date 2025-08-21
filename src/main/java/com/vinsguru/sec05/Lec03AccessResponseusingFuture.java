package com.vinsguru.sec05;

import com.vinsguru.sec05.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Lec03AccessResponseusingFuture {

    private static final Logger log = LoggerFactory.getLogger(Lec03AccessResponseusingFuture.class);

    public static void main(String[] args) throws Exception {
        try(var executer = Executors.newVirtualThreadPerTaskExecutor()){
            var product1 = executer.submit(() -> Client.getProduct(1));
            var product2 = executer.submit(() -> Client.getProduct(2));
            var product3 = executer.submit(() -> Client.getProduct(3));
            log.info("product-1: {}",product1.get());
            log.info("product-2: {}",product2.get());
            log.info("product-3: {}",product3.get());
        }
    }

}
