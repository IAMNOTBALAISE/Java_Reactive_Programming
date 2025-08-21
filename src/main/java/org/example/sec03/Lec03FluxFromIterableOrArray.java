package org.example.sec03;

import org.example.common.Util;
import reactor.core.publisher.Flux;

import java.util.List;

public class Lec03FluxFromIterableOrArray {


    public static void main(String[] args) {


        var list = List.of("a", "b", "c", "d", "e");

        Flux.fromIterable(list).subscribe(Util.subscriber());

        Integer [] array = {1, 2, 3, 4, 5};
        Flux.fromArray(array).subscribe(Util.subscriber("Array Subscriber"));
    }
}
