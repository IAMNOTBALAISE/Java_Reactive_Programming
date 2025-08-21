package org.example.sec03.client;

import org.example.common.AbstractHttpClient;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class AssignmentExternalServiceClient extends AbstractHttpClient {


    public Flux<Integer> getStockPrices() {

        return this.httpClient.get().uri("/demo02/stock/stream")
                .responseContent()
                .asString()
                .map(Integer::parseInt);

    }
}
