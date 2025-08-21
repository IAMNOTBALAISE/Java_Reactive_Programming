package org.example.sec07;


/*


Get all the users and build 1 object as shown here.
record UserInformationInteger userId, String username, Integer balance, List<Order> orders){}
 */


import org.example.common.Util;
import org.example.sec07.applications.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public class Lec16Assignment {

    record UserInformation(Integer userId, String username, Integer balance, List<Order> orders){

    }

    public static void main(String[] args) {

        UserService.getAllUsers()
                .flatMap(user -> getUserInformation(user)).subscribe(Util.subscriber());


    }


    public static Mono<UserInformation> getUserInformation(User user) {

        return Mono.zip(
                PaymentService.getUserBalance(user.id()),
                OrderService.getUsersOrders(user.id()).collectList()

        )
                .map( t -> new UserInformation(user.id(), user.username(), t.getT1(),t.getT2()));

    }
}
