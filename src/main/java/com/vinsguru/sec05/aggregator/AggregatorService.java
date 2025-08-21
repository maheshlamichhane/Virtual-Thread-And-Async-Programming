package com.vinsguru.sec05.aggregator;

import com.vinsguru.sec05.externalservice.Client;

import java.util.concurrent.ExecutorService;


public class AggregatorService {

    private final ExecutorService executerService;

    public AggregatorService(ExecutorService executorService) {
        this.executerService = executorService;
    }

    public ProductDto getProductDto(int id) throws Exception{
        var product = executerService.submit(() -> Client.getProduct(id));
        var rating = executerService.submit(() -> Client.getRating(id));
        return new ProductDto(id,product.get(),rating.get());
    }
}
