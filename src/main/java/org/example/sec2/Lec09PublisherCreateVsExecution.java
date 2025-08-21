package org.example.sec2;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class Lec09PublisherCreateVsExecution {

    private static final Logger logger = LoggerFactory.getLogger(Lec09PublisherCreateVsExecution.class);

    public static void main(String[] args) {


        getName().subscribe(Util.subscriber());
    }


    private static Mono<String> getName(){

        logger.info("entered the method.");

        return Mono.fromSupplier(() -> {

            logger.info("Generating name...");
            Util.sleepSeconds(3);
            return Util.faker().name().firstName();

            //creating vs execution is different because creating a publisher is very lightweight operation but execution is heavy operation so
            // that why using fromSupplier is better because it will only execute when someone subscribe to it

        });

    }

}
