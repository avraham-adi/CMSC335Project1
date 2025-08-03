/*
 * Cylinder.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents the Cylinder shape, which extends the ThreeDimensionalShape class.
 * It implements the volume method to calculate the volume of a cylinder based on its radius and height.
 */

public class Cylinder extends ThreeDimensionalShape {
    
    private double radius;
    private double height;

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double volume() {
        return Math.PI * radius * radius * height;
    }

}
