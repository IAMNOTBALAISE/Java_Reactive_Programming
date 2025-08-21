package org.example.sec04;

import org.example.common.Util;
import reactor.core.publisher.Flux;

import java.util.stream.IntStream;

public class Lec05TakeOperator {

    public static void main(String[] args) {


//        IntStream.rangeClosed(1, 10).limit(3).forEach(System.out::println);


        takeUntil();



    }

    private static void take(){


        Flux.range(1, 10).
                log("take").
                take(3)
                .log("subscribe")
                .subscribe(Util.subscriber());

    }

    private static void takeWhile(){

        Flux.range(1, 10).
                log("take").
                takeWhile(i -> i < 5) // stop when the condition is not met
                .log("subscribe")
                .subscribe(Util.subscriber());


    }


    private static void takeUntil(){

        Flux.range(1, 10).
                log("take").
                takeUntil(i -> i < 5) // stop when the condition is  met + allow the last item
                .log("subscribe")
                .subscribe(Util.subscriber());


    }
}
