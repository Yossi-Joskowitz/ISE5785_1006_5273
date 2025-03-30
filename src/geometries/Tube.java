package geometries;

import primitives.*;

/**
 * This class represents a tube in 3D space, defined by a radius and a central axis (ray).
 */
public class Tube extends RadialGeometry {

    /**
     * The ray of the tube
     */
    private final Ray axis;

    /**
     * Constructor that creates a tube from a radius and an axis (ray).
     *
     * @param radius The radius of the tube.
     * @param axis   The central axis of the tube.
     * @throws IllegalArgumentException If the radius is less than or equal to zero.
     */
    public Tube(double radius, Ray axis) {
        super(radius);
        this.axis = axis;
    }

    /**
     * Returns the normal vector of the tube at a given point.
     *
     * @param point A point on the tube.
     * @return The normal vector to the tube at the given point.
     */
    @Override
    public Vector getNormal(Point point) {
        return null;
    }
}
