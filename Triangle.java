/*
 * Triangle.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents the Triangle shape, which extends the TwoDimensionalShape class.
 * It implements the area method to calculate the area of a triangle based on its base and height.
 */

public class Triangle extends TwoDimensionalShape {
    
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

}
