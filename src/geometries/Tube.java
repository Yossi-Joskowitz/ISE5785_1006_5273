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

    @Override
    public Vector getNormal(Point point) {
        double t = axis.getDirection().dotProduct(point.subtract(axis.getHead()));
        if (t == 0) {
            return point.subtract(axis.getHead()).normalize();
        }
        Point o = axis.getHead().add(axis.getDirection().scale(t));
        return point.subtract(o).normalize();
    }
    /**
     * Returns the axis of the tube.
     *
     * @return The axis of the tube.
     */
    public Ray getAxis() {
        return axis;
    }
}
