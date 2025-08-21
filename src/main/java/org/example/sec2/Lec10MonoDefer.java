package org.example.sec2;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;

public class Lec10MonoDefer {

    private static final Logger logger = LoggerFactory.getLogger(Lec10MonoDefer.class);

    //useful for delay the creation of the Mono until someone subscribes to it

    public static void main(String[] args) {


        Mono.defer(Lec10MonoDefer::createPublisher).subscribe(Util.subscriber()); //delay the publisher creation






    }

    private static Mono<Integer> createPublisher(){

         logger.info("Creating publisher...");

         Util.sleepSeconds(1);

        var list = List.of(1,2,3);

       return Mono.fromSupplier(() -> sum(list));

    }


    //time-consuming business logic
    private static int sum(List<Integer> list) {

        logger.info("finding the sum of {}", list);
        Util.sleepSeconds(3);
        return list.stream().mapToInt(a -> a).sum();
    }


}
