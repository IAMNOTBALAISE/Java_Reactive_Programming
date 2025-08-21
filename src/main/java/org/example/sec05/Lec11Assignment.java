package org.example.sec05;

import org.example.common.Util;
import org.example.sec2.client.ExternalServiceClient;

public class Lec11Assignment {


    public static void main(String[] args) {

        var client = new ExternalServiceClient();

        for(int i = 1; i <= 5; i++) {
            client.getProductName(i)
                    .subscribe(Util.subscriber());
        }

        Util.sleepSeconds(3);
    }
}
