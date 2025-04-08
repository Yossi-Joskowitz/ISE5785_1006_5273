package geometries;

import primitives.*;

import static primitives.Util.alignZero;

/**
 * This class represents a cylinder in 3D space, defined by a height and a central axis (ray).
 */
public class Cylinder extends Tube {

    /**
     * The height of the cylinder
     */
    private final double height;


    /**
     * Constructor that creates a cylinder from a height and an axis (ray) and a radius.
     *
     * @param height The height of the cylinder.
     * @param radius The radius of the cylinder.
     * @param axis   The central axis of the cylinder.
     * @throws IllegalArgumentException If the height is less than or equal to zero.
     */
    public Cylinder(double height, double radius, Ray axis) {
        super(radius, axis);
        if (alignZero(height) <= 0) {
            throw new IllegalArgumentException("The height must be greater than zero.");
        }
        this.height = height;
    }

    @Override
    public Vector getNormal(Point point) {
        // Get the direction vector of the axis and base point
        Vector dir = axis.getDirection();
        Point base = axis.getHead();

        // Check if the point is at the center of the bottom base
        if (point.equals(base)) {
            return dir.scale(-1); // Normal is opposite to the direction of the axis for bottom center
        }

        // Check if the point is at the center of the top base
        Point upperBase = base.add(dir.scale(height));
        if (point.equals(upperBase)) {
            return dir; // Normal points in the direction of the axis for top center
        }

        // Calculate projection (t) of the point onto the axis
        double t = alignZero(dir.dotProduct(point.subtract(base)));

        // Check if the point is on the bottom base
        if (t == 0) {
            return dir.scale(-1); // Normal points opposite to the axis at the bottom base
        }

        // Check if the point is on the top base
        if (alignZero(t - height) == 0) {
            return dir; // Normal points in the same direction as the axis at the top base
        }

        // Point is on the curved surface
        Point o = base.add(dir.scale(t)); // Closest point on the axis
        return point.subtract(o).normalize(); // Normal is perpendicular to the curved surface
    }
}
