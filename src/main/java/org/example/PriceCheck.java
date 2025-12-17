package org.example;

import java.util.HashMap;

public class PriceCheck {
    public static void main (String[] args) {


        HashMap<String, Double> priceList = new HashMap<>();

        priceList.put("Iphone 15", 38000.0);
        priceList.put("Samsung S24", 36000.0);
        priceList.put("Google Pixel 8", 30000.0);

        System.out.println("--- Прайс-Лист ---");


        for (String productName : priceList.keySet()) {
            Double price = priceList.get(productName);
            System.out.println(productName + " коштує: " + price + " грн");
        }
    }
}
