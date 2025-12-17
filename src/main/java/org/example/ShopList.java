package org.example;

import java.util.ArrayList;

public class ShopList {
    public static void main (String[] args) {

        ArrayList<Product> productList = new ArrayList<>();

        Product p1 = new Product("iPhone 15", 40000.0, true);
        productList.add(p1);

        Product p2 = new Product("MacBook Air", 52000.0, true);
        productList.add(p2);

        Product p3 = new Product("Samsung", 48000.0, true);
        productList.add(p3);

        System.out.println("--- Мій кошик (" + productList.size() + "товарів) ---");

        for (Product item : productList) {

            item.printProductInfo();
        }
    }
}
