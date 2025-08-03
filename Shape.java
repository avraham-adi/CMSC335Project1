/*
 * Shape.java
 * Adi Avraham
 * June 21st, 2025
 * This abstract class represents the base class for all shapes.
 * It contains a field for the number of dimensions and a method to retrieve it.
 */

public abstract class Shape {
    
    protected int numberOfDimensions;

    public int getNumberOfDimensions() {
        return numberOfDimensions;
    }

}