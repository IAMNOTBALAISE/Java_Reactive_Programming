package org.example.sec05;

import org.example.common.Util;
import reactor.core.publisher.Flux;

public class Lec02HandleUntilAssignment {

    public static void main(String[] args) {


        demo2Until();

    }


    private static void demo2(){

        Flux.<String>generate(synchronousSink -> {

            var country =  Util.faker().country().name();
            synchronousSink.next(country);



        }).takeUntil(c -> c.equalsIgnoreCase("canada")).subscribe(Util.subscriber());

    }

    private static void demo2Until(){

        Flux.generate(sink -> sink.next(Util.faker().country().name()))
                .handle((item, sink) -> {
                    sink.next(item);
                    if(item.toString().equalsIgnoreCase("canada")){
                        sink.complete();
                    }
                }).subscribe(Util.subscriber());

    }
}
