package org.example.sec07.helper;

import reactor.core.publisher.Flux;

import java.time.Duration;

public class Kayak {

    public static Flux<Flight> getFlights(){

        return Flux.merge(
                AirCanada.getFlights(),
                Qatar.getFlights(),
                Emirates.getFlights()
        )
                .take(Duration.ofSeconds(2));
    }

}
