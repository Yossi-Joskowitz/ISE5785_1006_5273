package geometries;

import primitives.*;

import java.util.List;

import static primitives.Util.alignZero;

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
        Point p0 = ray.getHead();
        Vector v = ray.getDirection();

        if (p0.equals(center)) {
            return List.of(p0.add(v.scale(radius)));
        }

        Vector u = center.subtract(p0);

        double tm = alignZero(u.dotProduct(v));
        double d = alignZero(Math.sqrt(alignZero(u.lengthSquared() - (tm * tm))));

        if (d >= radius) {
            return null;
        }

        double th = alignZero(Math.sqrt(radius * radius - d * d));

        double t1 = alignZero(tm - th);
        double t2 = alignZero(tm + th);

        if (t1 > 0 && t2 > 0) {
            return List.of(ray.getPoint(t1), ray.getPoint(t2));
        } else if (t1 > 0) {
            return List.of(ray.getPoint(t1));
        } else if (t2 > 0) {
            return List.of(ray.getPoint(t2));
        }
        return null;
    }

}
