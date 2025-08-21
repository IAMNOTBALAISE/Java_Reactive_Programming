package org.example.sec06;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.util.concurrent.atomic.AtomicInteger;

public class Lec01ColdPublisher {

    private static final Logger logger = LoggerFactory.getLogger(Lec01ColdPublisher.class);


    public static void main(String[] args) {

        AtomicInteger atomicInteger = new AtomicInteger(0);
       var flux =  Flux.create(fluxsink -> {

            logger.info("invoked");
            for (int i = 0; i < 3; i++) {
                fluxsink.next(atomicInteger.incrementAndGet());
            }
            fluxsink.complete();

        });

       flux.subscribe(Util.subscriber("subscriber 1"));
       flux.subscribe(Util.subscriber("subscriber 2"));

    }

}
