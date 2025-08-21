package org.example.sec09;

import org.example.common.Util;
import org.slf4j.LoggerFactory;

import org.slf4j.Logger;
import reactor.core.publisher.Sinks;

import java.time.Duration;

public class Lec05MulticastDirectBestEffort {

    private static final Logger log = LoggerFactory.getLogger(Lec05MulticastDirectBestEffort.class);

    public static void main(String[] args) {

        demo2();

        Util.sleepSeconds(10); // to allow all the producers to complete before the main thread exits

    }

    private static void demo1(){


        System.setProperty("reactor.bufferSize.small", "16");

        //handle through which we would push items
        // onBackpressureBuffer - bounded queue
        var sink = Sinks.many().multicast().
                onBackpressureBuffer();

        // handle through which subscribers will receive items
        var flux = sink.asFlux();

        flux.subscribe(Util.subscriber("sam"));
        flux.delayElements(Duration.ofMillis(200)).subscribe(Util.subscriber("mike"));

        for (int i = 0; i<=100  ; i++) {

           var result =  sink.tryEmitNext(i);
           log.info("item: {}, result: {}", i, result);

        }


    }

    private static void demo2(){


        System.setProperty("reactor.bufferSize.small", "16");

        //handle through which we would push items
        // onBackpressureBuffer - bounded queue
        var sink = Sinks.many().multicast().
                directBestEffort();

        // handle through which subscribers will receive items
        var flux = sink.asFlux();

        flux.subscribe(Util.subscriber("sam"));
        flux.onBackpressureBuffer().delayElements(Duration.ofMillis(200)).subscribe(Util.subscriber("mike"));

        for (int i = 0; i<=100  ; i++) {

            var result =  sink.tryEmitNext(i);
            log.info("item: {}, result: {}", i, result);

        }


    }

}
