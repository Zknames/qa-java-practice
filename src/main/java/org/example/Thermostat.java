package org.example;

public class Thermostat {

    public static void main(String[] args) {
        int currentTemperature = 20;
        if (currentTemperature > 25) {
            System.out.println("Дуже спекотно. Вмикаю кондиціонер");
        } else if (currentTemperature < 19) {
            System.out.println("Дуже холодно. Вмикаю обігрів");
        } else {
            System.out.println("Температура комфортна залишаємо");
        }
    }
}
