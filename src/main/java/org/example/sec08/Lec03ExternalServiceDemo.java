package org.example.sec08;

import org.example.common.Util;
import org.example.sec08.client.ExternalServiceClient;
import org.example.sec08.client.ServerError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.util.retry.Retry;

import java.time.Duration;

/*

Differences between retry and repeat: Re-run the sequence only if an error happens and repeat will Re-run the sequence after it completes successfully
 */

public class Lec03ExternalServiceDemo {

    private static final Logger log = LoggerFactory.getLogger(Lec03ExternalServiceDemo.class);

    public static void main(String[] args) {


//        Flux.just("a")
//                .repeat(1)
//                .repeat(2)
//                .subscribe(Util.subscriber());
//        retry();

        Flux.just("a")
                .retry(1)
                .retry(2)
                .subscribe(Util.subscriber());

        Util.sleepSeconds(60);

    }

    private static void repeat(){

        var client = new ExternalServiceClient();

        client.getCountry()
                .repeat()
                .takeUntil(c -> c.equalsIgnoreCase("canada"))
                .subscribe(Util.subscriber());


    }


    private static void retry(){

        var client = new ExternalServiceClient();

        client.getProductName(1)
                .retryWhen(retryOnServerError())
                .subscribe(Util.subscriber());


    }

    private static Retry retryOnServerError(){

        return Retry.fixedDelay(20, Duration.ofSeconds(3))
                .filter(ex -> ServerError.class.equals(ex.getClass()))
                .doBeforeRetry(rs -> log.info("retrying {}", rs.failure().getMessage()));
    }
}
