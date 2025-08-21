package org.example.sec2;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.concurrent.CompletableFuture;

public class Lec08MonoFromFuture {

    private static final Logger logger = LoggerFactory.getLogger(Lec08MonoFromFuture.class);

    public static void main(String[] args) {

        //Lec08MonoFromFuture::getName is a method reference instead of calling the method directly fromFuture(getName()) which allow to method to only run when someone subscribe to it making it lazy
        Mono.fromFuture(Lec08MonoFromFuture::getName)
                .subscribe(Util.subscriber()); //this way has still an issue because if i remove the subsriber the line
        //generatin name will still be executed so we doing computation for nothing

        logger.info("Main thread is free to do other work...");

        Util.sleepSeconds(1);

    }

    //have to block the main thread to see the result

    //completableFuture is a futture that is not lazy unfortunately, everything has to be lazy in reactive programming
    private static CompletableFuture<String> getName(){

        return CompletableFuture.supplyAsync(() -> {

            logger.info("generating name");
            return Util.faker().name().firstName();
        });




    }
}
