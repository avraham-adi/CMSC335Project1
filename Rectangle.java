/*
 * Rectangle.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents the Rectangle shape, which extends the TwoDimensionalShape class.
 * It implements the area method to calculate the area of a rectangle based on its length and width.
 */

public class Rectangle extends TwoDimensionalShape {
    
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

}
