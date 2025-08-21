package org.example.sec05;


/*
Handle behaves like filter + map.
1 => -2
4 => do not send
7 => error
everything else => send as it is
 */


import org.example.common.Util;
import reactor.core.publisher.Flux;

public class Lec01Handle {



    public static void main(String[] args) {

//        Flux<Integer> flux = Flux.range(1, 10);
//
//       Flux<Integer> flux1 =  flux.handle((item,sink) -> {
//
//            sink.error(new RuntimeException("oops"));
//        });

        Flux.range(1, 3)
                .map(i -> i / (2 - i))
                .onErrorReturn(3).subscribe(Util.subscriber());

//        Flux.range(1, 10)
//                .filter(i -> i > 5)
//                .take(2)
//                .next()
//                .subscribe(System.out::println);
//
//        Flux<Integer> range = Flux.range(1, 10);
//        range.map(i -> i * 10);
//        range.subscribe(System.out::println);
//
//        Flux.range(1, 100)
//                .take(25)
//                .takeWhile(i -> i < 10)
//                .takeUntil(i -> i > 1 && i < 5)
//                .take(3)
//                .subscribe(Util.subscriber());
//
//
//        Flux.range(1,10).
//                filter(i -> i !=7)
//                .handle((item, sink) -> {
//
//          switch (item){
//              case 1 -> sink.next(-2);
//              case 4 -> { /* do not send */ }
//                case 7 -> sink.error(new RuntimeException("oops"));
//                default -> sink.next(item);
//          }
//
//        }).cast(Integer.class)
//                .subscribe(Util.subscriber());
//
//
//
//    }

    }


}
