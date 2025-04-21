package geometries;

import primitives.*;

import java.util.List;

/**
 * Sphere class represents a 3D sphere.
 */
public class Sphere extends RadialGeometry {

    /**
     * Center point of the sphere
     */
    private final Point center;

    /**
     * Sphere constructor that initializes the center and radius.
     *
     * @param center the center of the sphere
     * @param radius the radius of the sphere
     */
    public Sphere(Point center, double radius) {
        super(radius); // Call the constructor of RadialGeometry
        this.center = center;
    }

    @Override
    public Vector getNormal(Point point) {
        // Return the normal vector
        return point.subtract(center).normalize();
    }

    @Override
    public List<Point> findIntersections(Ray ray) {
        return null;
    }
}
