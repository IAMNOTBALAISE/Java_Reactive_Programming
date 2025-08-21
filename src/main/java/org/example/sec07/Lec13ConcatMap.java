package org.example.sec07;

import org.example.common.Util;
import org.example.sec07.Assignment.ExternalServiceClient;
import reactor.core.publisher.Flux;

public class Lec13ConcatMap {

    public static void main(String[] args) {


        var productService = new ExternalServiceClient();


        Flux.range(1,10)
                .concatMap(productService::getProduct)
                .subscribe(Util.subscriber());

        Util.sleepSeconds(3);

    }
}
