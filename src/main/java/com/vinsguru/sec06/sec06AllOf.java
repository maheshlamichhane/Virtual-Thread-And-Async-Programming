package com.vinsguru.sec06;

import com.vinsguru.sec06.aggregator.AggregatorService;
import com.vinsguru.sec06.aggregator.ProductDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

public class sec06AllOf {

    private static final Logger log = LoggerFactory.getLogger(sec06AllOf.class);

    public static void main(String[] args) throws Exception {
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        var aggregator = new AggregatorService(executor);

        var  futures= IntStream.rangeClosed(1,50).mapToObj(id -> CompletableFuture.supplyAsync(() -> aggregator.getProductDto(id),executor)).toList();


        CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();

        List<ProductDto> list = futures.stream().map(CompletableFuture::join)
                .toList();

        log.info("list: {}",list);
    }



    private static ProductDto toProductDto(Future<ProductDto> future){
        try{
            return future.get();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
