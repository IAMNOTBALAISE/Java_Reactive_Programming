package org.example.sec09;

import org.example.common.Util;
import org.slf4j.Logger;
import reactor.core.publisher.Sinks;

import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

public class Lec03SinkThreadSafety {

    private static final Logger log = org.slf4j.LoggerFactory.getLogger(Lec03SinkThreadSafety.class);

    public static void main(String[] args) {

        // This class is a placeholder for the example of thread safety in sinks.
        // The actual implementation would depend on the specific use case and requirements.

        log.info("Demonstrating thread safety in sinks...");

        // Example code demonstrating thread safety would go here.

        demo2();

    }

    private static void demo1(){


        //handle through which we would push items
        // onBackpressureBuffer - unbounded queue
        var sink = Sinks.many().unicast().onBackpressureBuffer();

        // handle through which subscribers will receive items
        var flux = sink.asFlux();

        var list = new ArrayList<>();

        flux.subscribe(list::add);

        for (int i = 0; i < 1000; i++) {

            var j = i;

            CompletableFuture.runAsync(() -> {

                sink.tryEmitNext(j);
            });
        }

        Util.sleepSeconds(2);

        log.info("list size: {}", list.size());

    }

    private static void demo2(){


        //handle through which we would push items
        // onBackpressureBuffer - unbounded queue
        var sink = Sinks.many().unicast().onBackpressureBuffer();

        // handle through which subscribers will receive items
        var flux = sink.asFlux();

        var list = new ArrayList<>();

        flux.subscribe(list::add);

        for (int i = 0; i < 1000; i++) {

            var j = i;

            CompletableFuture.runAsync(() -> {

                sink.emitNext(j,(signalType, emitResult) -> {

                    return Sinks.EmitResult.FAIL_NON_SERIALIZED.equals(emitResult);

                });
            });
        }

        Util.sleepSeconds(2);

        log.info("list size: {}", list.size());

    }
}
