package org.example.sec05;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

public class Lec05Subscribe {

    private static final Logger logger = LoggerFactory.getLogger("Lec05Subscribe");

    public static void main(String[] args) {

        Flux.range(1, 10).
                doOnNext(i -> logger.info("received {}", i))
                .doOnComplete(() -> logger.info("completed"))
                .doOnError(e -> logger.error("error", e))
                .subscribe();


    }
}
