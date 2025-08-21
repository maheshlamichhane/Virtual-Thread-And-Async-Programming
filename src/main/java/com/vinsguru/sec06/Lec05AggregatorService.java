package com.vinsguru.sec06;


import com.vinsguru.sec06.aggregator.AggregatorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executors;

public class Lec05AggregatorService {

    private static final Logger log = LoggerFactory.getLogger(Lec05AggregatorService.class);

    public static void main(String[] args) throws Exception {
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        var aggregator = new AggregatorService(executor);
        log.info("product={}",aggregator.getProductDto(151));
    }

}
