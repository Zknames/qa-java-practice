package org.example;

public class CinemaPrice {
    public static void main(String[] args) {
        int age = 24;
        int ticketPrice;

        if (age <= 12) {
            ticketPrice = 80;
            System.out.println("Вік 12 років Ціна 80 грн ");
        } else if (age >= 65) {
            ticketPrice = 90;
            System.out.println("Вік 65+ років. Ціна 90 грн");
        } else {
            ticketPrice = 120;
            System.out.println("Ціна вашого квитка: " + ticketPrice + " грн");
        }
    }
}
