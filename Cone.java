/*
 * Cone.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents the Cone shape, which extends the ThreeDimensionalShape class.
 * It implements the volume method to calculate the volume of a cone based on its radius and height.
 */

public class Cone extends ThreeDimensionalShape {
    
    private double radius;
    private double height;

    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double volume() {
        return (1.0 / 3) * Math.PI * radius * radius * height;
    }

}
