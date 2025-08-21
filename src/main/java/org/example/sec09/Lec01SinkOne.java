package org.example.sec09;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

public class Lec01SinkOne {

    public static final Logger log = LoggerFactory.getLogger(Lec01SinkOne.class);

    public static void main(String[] args) {


        demo3();


    }

    private static void demo1(){

        var sink = Sinks.one();

        var mono = sink.asMono();

//        sink.tryEmitValue("Hello, World!");

//        sink.tryEmitEmpty();

        sink.tryEmitError(new RuntimeException("oops!"));

        mono.subscribe(Util.subscriber());

    }

    public static void demo2() {

        var sink = Sinks.one();

        var mono = sink.asMono();

        sink.tryEmitValue("hi");

        mono.subscribe(Util.subscriber("sam"));
        mono.subscribe(Util.subscriber("john"));


    }

    public static void demo3() {

        var sink = Sinks.one();

        var mono = sink.asMono();

        mono.subscribe(Util.subscriber("sam"));

        sink.emitValue("hi",((signalType, emitResult) -> {
            log.info("hi");
            log.info(signalType.name());
            log.info(emitResult.name());
            return false;
        } ));

        sink.emitValue("hello",((signalType, emitResult) -> {

            log.info("hello");
            log.info(signalType.name());
            log.info(emitResult.name());
            return false;
        } )); // cant work, because mono is already completed




    }
}
