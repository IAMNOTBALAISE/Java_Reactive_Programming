package org.example.sec03.assignment;

import org.example.common.Util;
import org.example.sec03.client.AssignmentExternalServiceClient;
import org.example.sec03.client.ExternalServiceClient;

public class Lab12Assignment {

    public static void main(String[] args) {

        var client = new AssignmentExternalServiceClient();
        var subscriber = new StockPriceObserver();
        client.getStockPrices().subscribe(subscriber);

        Util.sleepSeconds(20);
    }
}
