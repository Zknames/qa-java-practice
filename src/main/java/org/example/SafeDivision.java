package org.example;

public class SafeDivision {
    public static void main(String[] args) {

        System.out.println("--- Тест 1: Успішне ділення ---");
        divide(10, 2);

        System.out.println("\n--- Тест 2: Ділення на нуль ---");
        divide(10, 0);
    }

        public static void divide(int a, int b) {

        try {

            int result = a / b;
            System.out.println("Результат ділення: " + result);

        } catch (ArithmeticException e) {
            System.out.println("🛑 Помилка: На нуль ділити не можна!");

        } finally {
            System.out.println("🔄 Операція завершена (цей текст завжди виводиться).");
        }
    }
}
