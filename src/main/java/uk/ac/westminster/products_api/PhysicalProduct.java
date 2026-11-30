package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product implements Discountable{


    private double weightKg;
    private String dimensions;
    private double discountedPrice;

    public PhysicalProduct(){

    }

    public PhysicalProduct(double weightKg, String dimensions, Long id, String name, double price){
        super(id, name, price);
        this.dimensions = dimensions;
        this.weightKg =weightKg;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }

    public void setDimensions(String dimensions) {
        this.dimensions = dimensions;
    }

    @Override
    public String getSummary() {
        return "Physical: " + getName()
                + " | Weight: " + weightKg;
    }

    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);
        discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}
