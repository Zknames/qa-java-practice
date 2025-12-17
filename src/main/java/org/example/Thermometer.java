package org.example;

public class Thermometer {

    public static void main(String[] args) {

        int curTemperature = 30;

        if (curTemperature > 15) {
            System.out.println("Не спекотно");
        } else if (curTemperature > 5) {
            System.out.println("Холодно");
        } else {
            System.out.println("Капець");
        }
    }
}