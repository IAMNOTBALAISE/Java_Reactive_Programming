package org.example.sec04;

import org.example.common.Util;
import org.example.sec04.helper.NameGenerator;
import reactor.core.publisher.Flux;

public class Lec02FluxCreateRefactor {

    public static void main(String[] args) {

        var generator = new NameGenerator();



        var flux = Flux.create(generator);


        flux.subscribe(Util.subscriber("sub1"));

        for(int i = 0; i < 4; i++) {
            generator.generate();

        }



    }
}
