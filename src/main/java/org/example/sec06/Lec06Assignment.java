package org.example.sec06;

import org.example.common.Util;
import org.example.sec06.Assignment.InventoryService;
import org.example.sec06.Assignment.RevenueService;
import org.example.sec06.Assignment.ServiceClient;

public class Lec06Assignment {

    public static void main(String[] args) {

        var client = new ServiceClient();
        var inventoryService = new InventoryService();
        var revenueService = new RevenueService();


        client.orderStream().subscribe(inventoryService::consume);
        client.orderStream().subscribe(revenueService::consume);

        inventoryService.stream().subscribe(Util.subscriber("inventory"));

        revenueService.stream().subscribe(Util.subscriber("revenue"));

    }



}
