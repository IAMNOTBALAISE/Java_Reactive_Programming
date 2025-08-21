package org.example.sec05;


/*
How to handle errors in a reactive pipeline
Flux. (...)
...
...
...
...
 */

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Lec06ErrorHandling {

    private static final Logger logger = LoggerFactory.getLogger(Lec06ErrorHandling.class);


    public static void main(String[] args) {

        Flux.range(1, 10)
                .map(i -> i == 5 ? 5 / 0 : i)
                //.onErrorReturn(-1)
                .onErrorContinue((ex,obj) -> logger.error("Error occurred: {}, object: {}", ex.getMessage(), obj))
//                .onErrorReturn(-3)
                .subscribe(Util.subscriber());

    }

    private static void onErrorComplete(){

        Mono.just(1)
                .onErrorComplete()
                .subscribe(Util.subscriber());

    }

    private static void onErrorResume(){
        Mono.error(new RuntimeException("error"))
//               .map(i -> i == 5 ? 5/0 : i)
                .onErrorResume(ArithmeticException.class, e -> fallback())
                .onErrorResume(ex -> fallback2())
                .onErrorReturn(-5)
                // .onErrorResume(ex -> fallback())
                .subscribe(Util.subscriber());

    }


    // when you want to return a hardcoded value in case of an error
    private static void onErrorReturn() {


        Flux.range(1, 10)
                .map(i -> i == 5 ? 5 / 0 : i)
                //.onErrorReturn(-1)
                .onErrorReturn(ArithmeticException.class, -1)
                .onErrorReturn(RuntimeException.class, -2)
                .subscribe(Util.subscriber());
    }


    private static Mono<Integer> fallback() {

        return Mono.fromSupplier(() -> Util.faker().random().nextInt(10, 100));


    }

    private static Mono<Integer> fallback2() {

        return Mono.just(Util.faker().random().nextInt(10, 1000));
    }
}