/*
 * Cube.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents the Cube shape, which extends the ThreeDimensionalShape class.
 * It implements the volume method to calculate the volume of a cube based on its side length.
 */

public class Cube extends ThreeDimensionalShape {

    private double sideLength;

    public Cube(double sideLength) {
        this.sideLength = sideLength;
    }

    public double volume() {
        return Math.pow(sideLength, 3);
    }

}
