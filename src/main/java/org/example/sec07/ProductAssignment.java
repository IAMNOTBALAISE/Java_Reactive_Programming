package org.example.sec07;


import org.example.common.Util;
import org.example.sec07.Assignment.ExternalServiceClient;

public class ProductAssignment {

    public static void main(String[] args) {

        var productService = new ExternalServiceClient();



        for(int i = 0; i < 10; i++) {
            productService.getProduct(i)
                    .subscribe(Util.subscriber("product-" + i));
        }
    }
}
