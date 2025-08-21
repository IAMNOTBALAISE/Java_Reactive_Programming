package org.example.sec08.client;

public class ClientError extends RuntimeException {


    public ClientError() {

        super("bad request");
    }
}
