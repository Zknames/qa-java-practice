package org.example;

public class DiscountedProduct extends Product {

    private double discount;

    public DiscountedProduct(String name, double price, boolean availability, double discount) {
        super(name, price, availability);
        this.discount = discount;
    }


    // Новий метод який розраховує та повертає ціну з урахуванням знижки
    public  double getPriceWithDiscount() {
        double originalPrice = getPrice();
        double discountAmount = originalPrice * this.discount;
        double finalPrice = originalPrice - discountAmount;
        return finalPrice;
    }

    public double getDiscount() {
        return this.discount;
    }
    public void setDiscount(double discount) {

        if (discount > 0 && discount <= 1.0) {
            this.discount = discount;
        } else {
            System.out.println ("Помилка: Знижка має бути між 0 та 1 (напр., 0.2 для 20%).");
        }
    }
}
