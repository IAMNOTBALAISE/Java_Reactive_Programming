package org.example.sec2;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;

public class Lec06MonoFromCallable {

    private static final Logger log = LoggerFactory.getLogger(Lec06MonoFromCallable.class);

    public static void main(String[] args) {


        var list = List.of(1,2,3); // we cannot use just here because we dont have a predefined value, we have to calculate it


        Mono.fromCallable(() -> { //fromCallable and from Supplier delay the execution until there is a subscriber which serves to avoid unnecessary computation
            try {
                return sum(list);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }).subscribe(Util.subscriber());


    }

    private static int sum(List<Integer> list) throws Exception{

        log.info("finding the sum of {}", list);
        return list.stream().mapToInt(a -> a).sum();
    }
}
