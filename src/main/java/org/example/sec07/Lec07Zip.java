package org.example.sec07;

/*

Zip
- we will subscribe to all the producers at the same time
- all or nothing
- all producers will have to emit an item

 */


import org.example.common.Util;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec07Zip {

    record Car(String body,String engine, String tires) {

    }

    public static void main(String[] args) {
        Flux.zip(getBody(),getEngine(),getTires())
                .map(t -> new Car(t.getT1(), t.getT2(), t.getT3()))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(10);
    }





    private static Flux<String> getBody(){

        return Flux.range(1,5)
                .map(i -> "Body " + i).
                delayElements(Duration.ofMillis(100));
    }

    private static Flux<String> getEngine(){
        return Flux.range(1,4)
                .map(i -> "Engine " + i).
                delayElements(Duration.ofMillis(200));
    }

    private static Flux<String> getTires(){

        return Flux.range(1,10)
                .map(i -> "Tire " + i).
                delayElements(Duration.ofMillis(75));
    }

//    private static Flux<Integer> producer4(){
//
//        return Flux.range(1,10);
//    }


}
