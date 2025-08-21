package org.example.sec2;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class Lec07MonoFromRunnable {

    private static final Logger logger = LoggerFactory.getLogger(Lec07MonoFromRunnable.class);

    public static void main(String[] args) {


        getProductName(2).subscribe(Util.subscriber());
        //have to do this because if there is no subscriber the notifyBusiness method will not be called
        

    }

    private static Mono<String> getProductName(int productId) {

        if(productId == 1){
            return Mono.fromSupplier(() -> Util.faker().commerce().productName());

        }
        return Mono.fromRunnable(() -> notifyBusiness(productId));
    }
    // its better to not use empty because we want to send what the customer as type so we understand what we want
     private static void notifyBusiness(int productId) {

         logger.info("Notifying business for unavailable productId: {}", productId);
     }
}
