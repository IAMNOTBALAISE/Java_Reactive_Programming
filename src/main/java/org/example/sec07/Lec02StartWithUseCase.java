package org.example.sec07;

import org.example.common.Util;
import org.example.sec07.helper.NameGenerator;

public class Lec02StartWithUseCase {

    public static void main(String[] args) {

        var nameGenerator = new NameGenerator();

        nameGenerator.generateNames()
                .take(2)
                .subscribe(Util.subscriber("Sam"));

        nameGenerator.generateNames()
                .take(3)
                .subscribe(Util.subscriber("Oliver"));

        nameGenerator.generateNames()
                .take(2)
                .subscribe(Util.subscriber("Mike"));
    }
}
