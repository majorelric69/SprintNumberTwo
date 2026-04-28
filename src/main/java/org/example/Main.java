package org.example;

import model.Food;
import model.Meat;
import model.Apple;
import model.constants.Colour;
import service.ShoppingCart;
public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, Colour.RED);
        Apple greenApple = new Apple(8, 60, Colour.GREEN);
        Food[] food = {meat, redApple, greenApple};
        ShoppingCart cart = new ShoppingCart(food);
        System.out.printf("Общая сумма товаров без скидки: %.2f рублей.%n", cart.priceWithoutDiscount());
        System.out.printf("Cумма товаров со скидкой: %.2f рублей.%n", cart.priceWithDiscount());
        System.out.printf("Сумма вегетарианских товаров без скидки: %.2f рублей.%n", cart.vegeterianWithoutDiscount());
    }
}