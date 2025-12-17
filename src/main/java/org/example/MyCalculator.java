package org.example;

public class MyCalculator {
    public static int add(int a, int b) {
        int sum = a + b;
        return sum;
    }
    public static void main(String[] args) {
        int result = add(100, 200);
        System.out.println("Результат Додавання : " + result);
    }
}
