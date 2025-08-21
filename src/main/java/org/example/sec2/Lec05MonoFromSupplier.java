package org.example.sec2;

import org.example.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.List;

public class Lec05MonoFromSupplier {

    private static final Logger log = LoggerFactory.getLogger(Lec05MonoFromSupplier.class);

    public static void main(String[] args) {


        var list = List.of(1,2,3);


        Mono.fromSupplier(() -> sum(list)).subscribe(Util.subscriber());


        //Difference between fromSupplier and fromCallable is that fromSupplier does not throw checked exceptions
        //Difference between just and fromSupplier is that fromSupplier is using method invocation to work
    }

    private static int sum(List<Integer> list) {

        log.info("finding the sum of {}", list);
        return list.stream().mapToInt(a -> a).sum();
    }


}
