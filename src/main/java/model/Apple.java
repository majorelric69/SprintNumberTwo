package model;
import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food implements Discountable {
    private String colour;
    public Apple(int amount, double price, boolean isVegetarian, String colour) {
        super(amount, price, isVegetarian);
        this.colour = colour;
    }
    @Override
    public double getDiscount() {
        if (this.colour == Colour.red)
        {return Discount.redAppleDiscount;}
        return 0;}
}