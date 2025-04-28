package geometries;

import primitives.*;

import java.util.List;

import static primitives.Util.isZero;

/**
 * This class represents a tube in 3D space, defined by a radius and a central axis (ray).
 */
public class Tube extends RadialGeometry {

    /**
     * The ray of the tube
     */
    protected final Ray axis;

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
        return isZero(t) ? point.subtract(axis.getHead()).normalize() :
                point.subtract(axis.getHead().add(axis.getDirection().scale(t))).normalize();

    }

    @Override
    public List<Point> findIntersections(Ray ray) {
        return null;
    }
}
