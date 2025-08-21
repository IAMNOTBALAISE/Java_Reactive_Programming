package org.example.sec06;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;

/*
Hot - 1 data producer for all the subscribers.
share => publish().refCount(1)
It need 1 min subscriber to emit data.
It stops when there is 0 subscriber.

Re-subcription - It starts again when there is a new subscriber.
To have min 2 subscribers to start emitting data use share(2) or publish().refCount(2)
 */

public class Lec02HotPublisher {

    private static final Logger log = LoggerFactory.getLogger(Lec02HotPublisher.class);

    public static void main(String[] args) {


        var movieFlux = movieStream().share();  //share(); // alias for  publish().refCount(1);

        Util.sleepSeconds(2);

        movieFlux.take(4)
                .subscribe(Util.subscriber("sam"));

        Util.sleepSeconds(3);

        movieFlux.take(3)
    .subscribe(Util.subscriber("john"));


        Util.sleepSeconds(15);

    }




    //movie theater example
    private static Flux<String> movieStream() {

        return Flux.generate(
                () -> {
                    log.info("received request for movie stream");
                    return 1;
                },
                (state,sink) -> {
                    var scene = "movie scene " + state;
                    log.info("playing: {}", scene);
                    sink.next(scene);
                    return  ++state;
                }
        )
        .take(10)
                .delayElements(Duration.ofSeconds(1))
                .cast(String.class);
    }

}
