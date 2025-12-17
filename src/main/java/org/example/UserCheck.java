package org.example;

public class UserCheck {
    public static void main(String[] args) {
        User user1 = new Admin(": Володимир");
        User user2 = new Customer(": Олена");

        System.out.println("--- Перевірка user1 ---");
        checkUserType(user1);

        System.out.println("--- Перевірка user2 ---");
        checkUserType(user2);
    }


    public static void checkUserType(User anyUser) {
        System.out.println("Аналізуємо користувача" + anyUser.getName());

        if (anyUser instanceof Admin) {
            System.out.println("РЕЗУЛЬТАТ: Це АДМІНІСТРАТОР.");
        }  else if (anyUser instanceof Customer) {
            System.out.println("РЕЗУЛЬТАТ: Це КЛІЄНТ.");
        } else {
            System.out.println("РЕЗУЛЬТАТ: Невідомий тип користувача.");
        }
    }
}
