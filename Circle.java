/*
 * Circle.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents the Circle shape, which extends the TwoDimensionalShape class.
 * It implements the area method to calculate the area of a circle based on its radius.
 */

public class Circle extends TwoDimensionalShape {

    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

}
