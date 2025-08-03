/*
 * TwoDimensionalShape.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents all two dimensional shapes, and extends the Shape class.
 * It implements the area method to calculate the area of a two-dimensional shape.
 */

public abstract class TwoDimensionalShape extends Shape {
    
    public TwoDimensionalShape() {
        numberOfDimensions = 2;
    }

    public abstract double area();
}