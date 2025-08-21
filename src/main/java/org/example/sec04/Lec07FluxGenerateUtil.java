package org.example.sec04;

import org.example.common.Util;
import reactor.core.publisher.Flux;

public class Lec07FluxGenerateUtil {

    public static void main(String[] args) {




    }

    private static void demo1(){

        Flux.generate(synchronousSink -> {

            var country =  Util.faker().country().name();
            synchronousSink.next(country);
            if (country.toLowerCase().equals("canada")) {
                synchronousSink.complete();
            }


        }).subscribe(Util.subscriber());

    }

    private static void demo2(){

        Flux.<String>generate(synchronousSink -> {

            var country =  Util.faker().country().name();
            synchronousSink.next(country);



        }).takeUntil(c -> c.equalsIgnoreCase("canada")).subscribe(Util.subscriber());

    }
}
