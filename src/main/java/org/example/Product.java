package org.example;

public class Product {

    // поля
    private String name;
    private double price;
    private boolean available;

    // конструктор
    public Product(String name, double price, boolean available) {
        this.name = name;
        this.price = price;
        this.available = available;
    }


    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Помилка: Ціна не може бути негативною.");
        }
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }


    public void printProductInfo() {
        System.out.println("Інформація про товар ");
        System.out.println("Назва: " + this.name);
        System.out.println("Ціна: " + this.price + " грн");

        System.out.println("Наявність: " + this.available);
        System.out.println("-----------------------------");
    }
}