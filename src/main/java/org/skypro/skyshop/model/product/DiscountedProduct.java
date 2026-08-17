package org.skypro.skyshop.model.product;

import java.util.UUID;

public class DiscountedProduct extends Product {

    private int basePrice;
    private int discountInPercentage;

    public DiscountedProduct(String name, int basePrice, int discountInPercentage,UUID id) {
        super(name,id);
        setBasePrice(basePrice);
        setDiscountInPercentage(discountInPercentage);
    }

    @Override
    public int getPrice() {
        return basePrice - (basePrice * discountInPercentage) / 100;
    }


    @Override
    public String toString() {
        return getName() + ": " + getPrice() + " (" + discountInPercentage + "%)";
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    public void setBasePrice(int basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Цена должна быть строго больше 0");//выброшено IllegalArgumentException
        }
        this.basePrice = basePrice;
    }

    public void setDiscountInPercentage(int discountInPercentage) {
        if (discountInPercentage > 100 || discountInPercentage < 0) {
            throw new IllegalArgumentException("Правила для процента скидки — процент должен быть числом в диапазоне от 0 до 100 включительно");
        }
        this.discountInPercentage = discountInPercentage;
    }
}



