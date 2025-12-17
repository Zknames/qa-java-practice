package org.example;

import java.util.Scanner;
import java.util.InputMismatchException;

public class ClasifikatorBalivUpdate {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Будь ласка, введіть ваш бал (від 0 до 100):");

        try {

            int bal = scanner.nextInt();

            if (bal < 0 || bal > 100) {
                System.out.println("Помилка: оцінка має бути в діапазоні від 0 до 100.");
            } else if (bal >= 90 && bal <= 100) {
                System.out.println("Відміно (A)");
            } else if (bal >= 80 && bal <= 89) {
                System.out.println("Добре (B)");
            } else if (bal >= 70 && bal <= 79) {
                System.out.println("Задовільно (C)");
            } else if (bal >= 60 && bal <= 69) {
                System.out.println("Посередньо (D)");
            } else {
                System.out.println("Незадовільно (F)");
            }

        } catch (InputMismatchException e) {
            System.out.println("Помилка вводу: Ви ввели не число.");
            System.out.println("Будь ласка, перезапустіть програму і введіть ціле число (наприклад, 85).");
        }
        scanner.close();
    }
}
