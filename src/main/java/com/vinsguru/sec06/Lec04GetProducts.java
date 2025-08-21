package com.vinsguru.sec06;

import com.vinsguru.sec05.externalservice.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class Lec04GetProducts {

    private static final Logger log = LoggerFactory.getLogger(Lec04GetProducts.class);

    public static void main(String[] args) throws Exception {

        try(var executer = Executors.newVirtualThreadPerTaskExecutor()){

            var product1 = CompletableFuture.supplyAsync(() -> Client.getProduct(1),executer);
            var product2 = CompletableFuture.supplyAsync(() -> Client.getProduct(2),executer);
            var product3 = CompletableFuture.supplyAsync(() -> Client.getProduct(3),executer);


            log.info("product-1: {}",product1.get());
            log.info("product-2: {}",product2.get());
            log.info("product-3: {}",product3.get());

            log.info("hello");
        }
    }

}
