/*
 * Sphere.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents the Sphere shape, which extends the ThreeDimensionalShape class.
 * It implements the volume method to calculate the volume of a sphere based on its radius.
 */

public class Sphere extends ThreeDimensionalShape {
    
    private double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

}
