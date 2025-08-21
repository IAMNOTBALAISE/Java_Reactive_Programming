package org.example.common;

import org.example.subscriber.SubscriberImpl;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultSubscriberImpl<T> implements Subscriber<T> {


        private static final Logger log = LoggerFactory.getLogger(DefaultSubscriberImpl.class);

        private final String name;

        public DefaultSubscriberImpl(String name) {
            this.name = name;
        }

//        private Subscription subscription;
//
//        public Subscription getSubscription() {
//            return subscription;
//        }

        @Override
        public void onSubscribe(Subscription subscription) {


            subscription.request(Long.MAX_VALUE); // Request an unbounded number of items



            //when doing this   mono.subscribe(i -> logger.info("received {}", i),
            //                err ->logger.error("error", err),
            //                () -> logger.info("completed"));;
            // it will do on behalf of us the request so dont need to do subscription.request(Long.MAX_VALUE);
        }

        @Override
        public void onNext(T item) {
            log.info("{} Received: {}",this.name, item);
            // Process the email here
            // For example, you could print it or store it in a database
            // System.out.println("Processing email: " + email);

        }

        @Override
        public void onError(Throwable throwable) {

            log.error("Error occurred: {}", this.name, throwable);
        }

        @Override
        public void onComplete() {

            log.info("{}: receive Completed ", this.name);

        }
}
