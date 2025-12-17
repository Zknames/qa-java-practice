package org.example;

import java.util.HashSet;

public class CategoryCheck {
    public static void main(String[] args) {

        HashSet<String> categories = new HashSet<>();

        categories.add("Електроніка");
        categories.add("Одяг");
        categories.add("Побутова Техніка");
        System.out.println("Всі категорії :" + categories);

        String searchCategory = "Одяг";

        int count = categories.size();
        System.out.println("Кількість категорій: " + count);

        boolean isPresent = categories.contains(searchCategory);

        if (isPresent) {
            System.out.println("✅ Категорія '" + searchCategory + "' знайдена!");
        } else {
            System.out.println("❌ Категорія '" + searchCategory + "' відсутня.");
        }
    }
}
