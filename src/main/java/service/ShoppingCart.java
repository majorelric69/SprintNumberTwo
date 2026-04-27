package service;
import model.Food;
import model.Discountable;

public class ShoppingCart {
    Food[] food = new Food[2];

    public ShoppingCart(Food[] food) {
        this.food = food;
    }

    public double priceWithoutDiscount() {
        double total = 0.0;
        for (int i = 0; i < food.length; i++) {
            total += food[i].getAmount() * food[i].getPrice();
        }
        return total;
    }

    public double priceWithDiscount() {
        double total = 0.0;
        for (int i = 0; i < food.length; i++) {
            double itemTotal = food[i].getAmount() * food[i].getPrice();
            if (food[i] instanceof Discountable) {
                Discountable discountable = (Discountable) food[i];
                double discount = discountable.getDiscount();
                itemTotal = itemTotal * (1 - discount / 100);
            }
            total += itemTotal;
        }
        return total;
    }

    public double vegeterianWithoutDiscount() {
        double total = 0;
        for (int i = 0; i < food.length; i++) {
            if (food[i].isVegetarian()) {
                total += food[i].getAmount() * food[i].getPrice();
            }
        }
        return total;
    }
}
