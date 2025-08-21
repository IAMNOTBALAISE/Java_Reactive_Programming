package org.example.sec08.client;

public class ServerError extends RuntimeException {
    public ServerError() {
        super("server error");
    }
}
