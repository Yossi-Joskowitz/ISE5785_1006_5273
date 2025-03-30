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

    /**
     * Returns the normal vector of the cylinder at a given point.
     *
     * @param point A point on the cylinder.
     * @return The normal vector to the cylinder at the given point.
     */
    @Override
    public Vector getNormal(Point point) {
        return null;
    }
}
