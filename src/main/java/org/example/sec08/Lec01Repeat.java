package org.example.sec08;


/*

      repeat operator simply resubscribes when it sees complete signal.
      it does not like error signal.
 */

import org.example.common.Util;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

public class Lec01Repeat {

    public static void main(String[] args) {


        Flux.just(1,2,4)
                .repeat(2)
                .subscribe(Util.subscriber());

       // demo4();

        Util.sleepSeconds(10);

    }

    private static void demo1(){

        getCountryName().repeat(3).subscribe(Util.subscriber());

    }

    private static void demo2(){

        getCountryName()
                .repeat()
                .takeUntil(c -> c.equalsIgnoreCase("canada"))
                .subscribe(Util.subscriber());

    }

    private static void demo3(){

        var atomicInteger = new AtomicInteger(0);
        getCountryName()
                .repeat(() -> atomicInteger.incrementAndGet() < 3)
                .subscribe(Util.subscriber());

    }

    private static void demo4(){


        getCountryName()
                .repeatWhen(flux -> flux.delayElements(Duration.ofSeconds(2)).take(2))
                .subscribe(Util.subscriber());

    }

    private static Mono<String> getCountryName(){

        return Mono.fromSupplier(() -> Util.faker().country().name()); // non-blocking IO
    }

}
