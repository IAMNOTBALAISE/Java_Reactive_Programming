package org.example.sec2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class lec03MonoSubscribe {

    private static final Logger logger = LoggerFactory.getLogger(lec03MonoSubscribe.class);

    public static void main(String[] args) {

        var mono = Mono.just(1).map(i -> i / 0);


        mono.subscribe(i -> logger.info("received {}", i),
                err ->logger.error("error", err),
                () -> logger.info("completed"),
                subscription -> subscription.request(10)
        );



    }
}
