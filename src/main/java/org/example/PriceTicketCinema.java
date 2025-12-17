package org.example;

public class PriceTicketCinema {
    public static void main(String[] args) {
        int age = 18;
        int TicketPrice;

        if (age <= 18) {
            TicketPrice = 25;
            System.out.println("Ціна вашого квитка: " + TicketPrice + "грн" );
        } else if (age >= 60) {
            TicketPrice = 50;
            System.out.println("Ціна вашого квитка: " + TicketPrice + "грн" );
        } else if (age >= 19 && age <= 25) {
            TicketPrice = 75;
            System.out.println("Ціна вашого квитка: " + TicketPrice + "грн" );
        } else {
            TicketPrice = 100;
            System.out.println("Ціна вашого квитка: " + TicketPrice + "грн" );
        }
    }
}
