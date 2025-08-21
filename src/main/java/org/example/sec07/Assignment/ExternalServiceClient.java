package org.example.sec07.Assignment;

import org.example.common.AbstractHttpClient;
import org.example.common.Util;
import reactor.core.publisher.Mono;

public class ExternalServiceClient extends AbstractHttpClient {


    public Mono<Product> getProduct(int productId) {

       return Mono.zip(
               getProductName(productId),
                getReview(productId),
                getPrice(productId)
       )
               .map(tuple -> new Product(
                       tuple.getT1(),
                          tuple.getT2(),
                          tuple.getT3()
                       )
               );
    }


    public Mono<String> getProductName(int productId) {

        return get("/demo05/product/" + productId);

    }

    public Mono<String> getReview(int productId) {

        return get("/demo05/review/" + productId);

    }

    public Mono<String> getPrice(int productId) {

        return get("/demo05/price/" + productId);

    }

    public Mono<String> get(String path) {

        return this.httpClient.get()
                .uri(path)
                .responseContent()
                .asString()
                .next();
    }
}
