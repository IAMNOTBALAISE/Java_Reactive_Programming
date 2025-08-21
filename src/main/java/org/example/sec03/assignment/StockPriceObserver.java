package org.example.sec03.assignment;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class StockPriceObserver implements Subscriber<Integer> {

    private static final Logger log = LoggerFactory.getLogger(StockPriceObserver.class);
    private int quantity = 0;
    private int balance = 1000;
    private Subscription subscriptipon;

    @Override
    public void onSubscribe(Subscription subscription) {

        subscription.request(Long.MAX_VALUE);
        this.subscriptipon = subscription;
    }

    @Override
    public void onNext(Integer price) {

        if (price < 90 && balance >= price ) {
            quantity ++;
            balance = balance-price;
            log.info("Buying stock at price: {}, Quantity: {}, Balance: {}", price, quantity, balance);
        } else if (price > 110 && quantity > 0) {
            log.info("Selling {} quantities at {}", quantity, price);
            balance = balance + (price * quantity);
            quantity = 0;
            subscriptipon.cancel();
            log.info("Profit {} ", balance - 1000);

        }

    }

    @Override
    public void onError(Throwable throwable) {

        log.error("Error", throwable);
    }

    @Override
    public void onComplete() {

        log.info("Completed");

    }
}
