package com.vinsguru.sec06.aggregator;

import com.vinsguru.sec05.externalservice.Client;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;


public class AggregatorService {

    private final ExecutorService executerService;

    public AggregatorService(ExecutorService executorService) {
        this.executerService = executorService;
    }

    public ProductDto getProductDto(int id){
        try{
            var product = CompletableFuture.supplyAsync(()-> Client.getProduct(id),executerService)
                    .exceptionally(ex -> "product not found");
            var rating = CompletableFuture.supplyAsync(() -> Client.getRating(id),executerService)
                    .exceptionally(hl -> -1)
                    .orTimeout(750, TimeUnit.MILLISECONDS)
                    .exceptionally(ex -> -2);

            return new ProductDto(id,product.join(),rating.join());
        }
        catch (Exception e){
            return null;
        }

    }
}
