package org.example;

public class ExceptionTest {
    public static void main(String[] args) {

        System.out.println("--- Тест 1: Хороша ціна ---");

        try {
            checkPrice(100.0);
        } catch (InvalidPriceException e) {
            System.out.println("Спіймали помилку: " + e.getMessage());
        }

        System.out.println("\n--- Тест 2: Погана ціна ---");
        try {
            checkPrice(-50.0);
            System.out.println("Цей текст не надрукується");
        } catch (InvalidPriceException e) {
            System.out.println("🛑 УВАГА! Спіймали помилку: " + e.getMessage());
        }
    }

    public static void checkPrice(double price) throws InvalidPriceException {

        if (price <= 0) {
            throw new InvalidPriceException("Ціна не може бути: " + price);

        } else {
            System.out.println("Ціна " + price + "є коректною.");
        }
    }
}