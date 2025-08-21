package org.example.sec09;

import org.example.common.Util;
import org.example.sec09.assignment.SlackMember;
import org.example.sec09.assignment.SlackRoom;

public class Lec08SlackAssignment {

    public static void main(String[] args) {

        var room = new SlackRoom("reactor");
        var sam = new SlackMember("sam");
        var john = new SlackMember("john");
        var mike = new SlackMember("mike");

        // add 2 members

        room.addMember(sam);
        room.addMember(john);

        sam.says("Hi all..");
        Util.sleepSeconds(4);

        john.says("Hello, everyone!");
        sam.says("Hi all..");
        Util.sleepSeconds(4);

        room.addMember(mike);
        mike.says("Hi all..");



    }
}
