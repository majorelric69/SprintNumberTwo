package org.example;

import model.Food;
import model.Meat;
import model.Apple;
import model.constants.Colour;
import service.ShoppingCart;
public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100, false);
        Apple redApple = new Apple(10, 50, true, Colour.red);
        Apple greenApple = new Apple(8, 60, true, Colour.green);
        Food[] food = {meat, redApple, greenApple};
        ShoppingCart cart = new ShoppingCart(food);
        System.out.println("Cумма товаров без скидки: " + cart.priceWithoutDiscount() + " рублей");
        System.out.println("Cумма товаров со скидкой: " + cart.priceWithDiscount() + " рублей");
        System.out.println("Сумма вегетарианских товаров без скидки: " + cart.vegeterianWithoutDiscount() + " рублей");
    }
}