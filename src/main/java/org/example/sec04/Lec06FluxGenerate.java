package org.example.sec04;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

public class Lec06FluxGenerate {


    private static final Logger logger = LoggerFactory.getLogger(Lec06FluxGenerate.class);

    public static void main(String[] args) {

        //Generate handle the loop by itself based on the downstream demand

        //The difference between generate and create is that generate is synchronous and create is asynchronous

       // In Reactor, generate is for synchronous, stateful, one-item-at-a-time emission (like a loop),
        // while create is for asynchronous,
        // multi-item, push-style emission driven by external events.
        Flux.generate(synchronousSink -> {
            logger.info("Invoked");
            synchronousSink.next(1);
           // synchronousSink.next(2);
           //synchronousSink.complete();
            synchronousSink.error(new RuntimeException("Error"));
        }) .take(4) //will be longMax value requested if not used
                .subscribe(Util.subscriber());

    }
}
