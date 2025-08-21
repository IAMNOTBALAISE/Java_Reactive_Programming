package org.example.sec09.assignment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Consumer;

public class SlackMember {

    private static Logger logger = LoggerFactory.getLogger(SlackMember.class);

    private final String name;

    private Consumer<String> messageConsumer;

    public SlackMember(String name) {
        this.name = name;
        logger.info("SlackMember created: {}", name);
    }

    public String getName() {
        return name;
    }

    public void says(String message) {

        this.messageConsumer.accept(message);
    }
    void setMessageConsumer(Consumer<String> messageConsumer) {
        this.messageConsumer = messageConsumer;
    }

    void receive(String message) {
        logger.info(message);
    }
}
