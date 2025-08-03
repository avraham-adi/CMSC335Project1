/*
 * Torus.java
 * Adi Avraham
 * June 21st, 2025
 * This class represents the Torus shape, which extends the ThreeDimensionalShape class.
 * It implements the volume method to calculate the volume of a torus based on its major and minor radius.
 */

public class Torus extends ThreeDimensionalShape {

    private double majorRadius;
    private double minorRadius;

    public Torus(double majorRadius, double minorRadius) {
        this.majorRadius = majorRadius;
        this.minorRadius = minorRadius;
    }

    @Override
    public double volume() {
        // Volume of a torus: V = (π * r^2) * (2 * π * R)
        // where r is the minor radius and R is the major radius
        return Math.PI * Math.pow(minorRadius, 2) * (2 * Math.PI * majorRadius);
    }

}
