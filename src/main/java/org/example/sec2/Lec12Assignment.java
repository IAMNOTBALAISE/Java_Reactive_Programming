package org.example.sec2;

import org.example.common.Util;
import org.example.sec2.Assignment.FileServiceImpl;

public class Lec12Assignment {

    public static void main(String[] args) {

        var fileService = new FileServiceImpl();

        fileService.write("file.txt", "Hello, World!").subscribe(Util.subscriber());

        fileService.read("file.txt").subscribe(Util.subscriber());

        fileService.delete("file.txt").subscribe(Util.subscriber());

    }
}
