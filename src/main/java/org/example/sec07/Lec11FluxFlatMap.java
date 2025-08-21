package org.example.sec07;

import org.example.common.Util;
import org.example.sec07.applications.OrderService;
import org.example.sec07.applications.User;
import org.example.sec07.applications.UserService;

public class Lec11FluxFlatMap {

    public static void main(String[] args) {


        UserService.getAllUsers()
                .map(User::id)
                .flatMap(OrderService::getUsersOrders)
                .subscribe(Util.subscriber());

        Util.sleepSeconds(3);
    }
}
