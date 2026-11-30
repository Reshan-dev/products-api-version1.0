package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product{


    private double weightKg;
    private String dimensions;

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
}
