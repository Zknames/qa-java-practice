package org.example;

public class PriceCinema {
    public static void main(String[] args) {
        int age = 30;
        int TicketPrice;

        if (age <= 15) {
            TicketPrice = 50;
            System.out.println("Вік до 15 років. Ціна = 50 грн");
        } else if (age >= 60) {
                TicketPrice = 100;
                System.out.println("Вік від 60 років. Ціна = 100 грн");
            } else {
                TicketPrice = 150;
                System.out.println("Ціна вашого квитка: " + TicketPrice + "грн");
            }
        }
    }