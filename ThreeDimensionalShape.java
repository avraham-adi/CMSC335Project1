/*
 * ThreeDimensionalShape.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents all three dimensional shapes, and extends the Shape class.
 * It implements the volume method to calculate the volume of a three-dimensional shape.
 */

public abstract class ThreeDimensionalShape extends Shape {
    
    public ThreeDimensionalShape() {
        numberOfDimensions = 3;
    }

    public abstract double volume();
}