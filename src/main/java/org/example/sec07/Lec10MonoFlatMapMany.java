package org.example.sec07;

/*
Sequential non-blocking IO calls!
flatMap is used to flatten the inner publisher / to subscribe to the inner publisher
Mono is supposed to be 1 item - what if the flatMap returns multiple items!?


 */


import org.example.common.Util;
import org.example.sec07.applications.Order;
import org.example.sec07.applications.OrderService;
import org.example.sec07.applications.UserService;

public class Lec10MonoFlatMapMany {

    public static void main(String[] args) {

        UserService.getUserId("mike")
                .flatMapMany(OrderService::getUsersOrders)
                .subscribe(Util.subscriber());

        Util.sleepSeconds(3);

    }
}
