package org.example;

public class Store {
    public static void main(String[] args) {
        Product product1 = new Product("Телефон", 15000.0, true);
        Product product2 = new Product("Ноутбук", 42000.0, false);
        Product product3 = new Product("Samsung", 48000.0, true);

        product1.printProductInfo();
        product2.printProductInfo();
        product3.printProductInfo();
    }
}
