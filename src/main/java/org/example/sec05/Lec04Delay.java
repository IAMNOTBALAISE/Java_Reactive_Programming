package org.example.sec05;

import org.example.common.Util;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec04Delay {

    public static void main(String[] args) {

        Flux.range(1, 10)
                .log()
               .delayElements(Duration.ofSeconds(1)) // operate by another thread so we need to sleep the main thread
                .subscribe(Util.subscriber());

        // keeps producing every second so it dont request all at the same time


        Util.sleepSeconds(12);
    }
}
