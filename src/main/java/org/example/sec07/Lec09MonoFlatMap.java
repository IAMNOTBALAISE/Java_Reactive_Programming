package org.example.sec07;

import org.example.common.Util;
import org.example.sec07.applications.PaymentService;
import org.example.sec07.applications.User;
import org.example.sec07.applications.UserService;

/*
flatMap is used to flatten the inner publisher/ to subscribe to the inner publisher
 */
public class Lec09MonoFlatMap {

    public static void main(String[] args) {

        /*
        We have username.
        Get user account balance
         */

        UserService.getUserId("sam")
                .flatMap(PaymentService::getUserBalance).subscribe(Util.subscriber());
    }
}
