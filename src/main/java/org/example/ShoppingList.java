package org.example;

public class ShoppingList {
    public static void main(String[] args) {

        String[] Products = {"Хліб", "Молоко", "Яйця", "Борошно"};
        System.out.println("Мій список покупок:");
            for (String product : Products) {
                System.out.println(product);
        }
    }
}
