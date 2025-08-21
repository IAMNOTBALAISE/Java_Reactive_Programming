package org.example.sec07;

import org.example.common.Util;
import org.example.sec07.Assignment.ExternalServiceClient;
import reactor.core.publisher.Flux;

public class Lec12FluxFlatMapAssignment {

    public static void main(String[] args) {


        var productService = new ExternalServiceClient();


        Flux.range(1,10)
                .flatMap(productService::getProduct)
                .subscribe(Util.subscriber());

        Util.sleepSeconds(3);

    }
}
