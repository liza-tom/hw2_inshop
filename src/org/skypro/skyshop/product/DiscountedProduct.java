package org.skypro.skyshop.product;

public class DiscountedProduct extends Product{
    int basePrice;
    int discount;

    public DiscountedProduct(String name, int basePrice, int discount) throws IllegalArgumentException{
        super(name);
        if (basePrice <= 0){
            throw new IllegalArgumentException("Price is less than 0");
        }
        this.basePrice = basePrice;
        if (discount > 100 || discount < 0) {
            throw new IllegalArgumentException("Discount is out of (0, 100)");
        }
        this.discount = discount;

    }
    @Override
    public int getPrice() {
        return (int) (basePrice * (100 - discount) / 100.0);
    }
    @Override
    public String toString(){
        return getName() + ": " + basePrice + " (" + discount + "%)";
    }
    @Override
    public boolean isSpecial(){
        return true;
    }
}
