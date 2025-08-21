package org.example.sec07;

import org.example.common.Util;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Lec14CollectList {

    public static void main(String[] args) {

        Flux.range(1, 10)
                .collectList()
                .subscribe(Util.subscriber());
    }
}
