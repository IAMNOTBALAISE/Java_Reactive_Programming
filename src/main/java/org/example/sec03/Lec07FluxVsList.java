package org.example.sec03;

import org.example.common.Util;
import org.example.sec03.helper.NameGenerator;
import org.example.subscriber.SubscriberImpl;

public class Lec07FluxVsList {

    public static void main(String[] args) {

//        var list = NameGenerator.getNamesList(10);
//        System.out.println(list);


        var subscriber = new SubscriberImpl();
        NameGenerator.getNamesFlux(10).subscribe(subscriber);

        subscriber.getSubscription().request(3);
        subscriber.getSubscription().cancel();
        //With the subscriber cancelled, the flux will not emit any more items which allow better reactivity
    }
}
