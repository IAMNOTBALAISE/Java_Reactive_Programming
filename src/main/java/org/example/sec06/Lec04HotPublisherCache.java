package org.example.sec06;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec04HotPublisherCache {

    private static final Logger log = LoggerFactory.getLogger(Lec04HotPublisherCache.class);

    public static void main(String[] args) {


        var stockFlux = stockStream().replay(1).autoConnect(0);  //replat will cache the last emitted item and autoConnect will start the stream without any subscriber

        Util.sleepSeconds(4);

        log.info("sam joining");

        stockFlux.take(4)
                .subscribe(Util.subscriber("sam"));

        Util.sleepSeconds(4);

        log.info("john joining");

        stockFlux.take(3)
                .subscribe(Util.subscriber("john"));


        Util.sleepSeconds(15);

    }





    private static Flux<Integer> stockStream() {

        return Flux.generate( sink -> sink.next(Util.faker().random().nextInt(10,100)))
                .delayElements(Duration.ofSeconds(3))
                .doOnNext(price -> log.info("price: {}", price))
                .cast(Integer.class);
    }

}
