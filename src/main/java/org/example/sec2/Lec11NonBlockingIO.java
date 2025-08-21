package org.example.sec2;

import org.example.common.Util;
import org.example.sec2.client.ExternalServiceClient;

import java.util.logging.Logger;

public class Lec11NonBlockingIO {

private static final Logger logger = Logger.getLogger(Lec11NonBlockingIO.class.getName());

public static void main(String[] args) {


    var client = new ExternalServiceClient();

    logger.info("Starting Lec11NonBlockingIO");

    for (int i = 1; i <= 100; i++) {
//       var name =  client.getProductName(i).block();
//
//       logger.info(name);


        client.getProductName(i).subscribe(Util.subscriber());

                //.subscribe(Util.subscriber());
    }

    //its a non-blocking call, so it will not block the main thread so it will exit immediately not being able to see
    //the result of the call

    Util.sleepSeconds(2);



}

}
