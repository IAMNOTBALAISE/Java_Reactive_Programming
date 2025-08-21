package org.example.sec2;

import org.example.common.Util;
import reactor.core.publisher.Mono;



public class Lec04MonoEmptyError {

    public static void main(String[] args) {


        getUsername(1).subscribe(Util.subscriber("Username-1"));

        // s -> system.out.println("Received: " + s)
        // err -> {}



    }

    private static Mono<String> getUsername(int userId) {
        return switch(userId){
            case 1 -> Mono.just("sam");
            case 2 -> Mono.empty(); //null
        default -> Mono.error(new RuntimeException("Invalid user id: " + userId));
        };
    }
}
