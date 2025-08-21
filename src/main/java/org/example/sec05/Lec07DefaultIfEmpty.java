package org.example.sec05;

import org.example.common.Util;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

public class Lec07DefaultIfEmpty {

    public static void main(String[] args) {

        Mono.just("oli")
                .defaultIfEmpty("fallback")
                .subscribe(Util.subscriber());

        Flux.range(1, 10)
                .filter(i -> i > 11)
                .defaultIfEmpty(100) // if the flux is empty, emit the default value
                .subscribe(Util.subscriber("sub1"));

    }
}
