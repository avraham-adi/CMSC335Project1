/*
 * Square.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents the Square shape, which extends the TwoDimensionalShape class.
 * It implements the area method to calculate the area of a square based on its side length.
 */

public class Square extends TwoDimensionalShape {
    
    private double sideLength;

    public Square(double sideLength) {
        this.sideLength = sideLength;
    }

    @Override
    public double area() {
        return sideLength * sideLength;
    }

}
