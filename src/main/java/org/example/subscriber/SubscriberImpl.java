package org.example.subscriber;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Flow;

public class SubscriberImpl implements Subscriber<String> {

    private static final Logger log = LoggerFactory.getLogger(SubscriberImpl.class);

    private Subscription subscription;

    public Subscription getSubscription() {
        return subscription;
    }

    @Override
    public void onSubscribe(Subscription subscription) {

        this.subscription = subscription;

        //when doing this   mono.subscribe(i -> logger.info("received {}", i),
        //                err ->logger.error("error", err),
        //                () -> logger.info("completed"));;
        // it will do on behalf of us the request so dont need to do subscription.request(Long.MAX_VALUE);
    }

    @Override
    public void onNext(String email) {
        log.info("Received email: {}", email);
        // Process the email here
        // For example, you could print it or store it in a database
        // System.out.println("Processing email: " + email);

    }

    @Override
    public void onError(Throwable throwable) {

        log.error("Error occurred: {}", throwable);
    }

    @Override
    public void onComplete() {

        log.info("Completed");

    }
}
