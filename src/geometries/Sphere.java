package geometries;

import primitives.Point;
import primitives.Ray;
import primitives.Vector;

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
    public List<Intersection> calculateIntersectionsHelper(Ray ray) {
        Vector u;
        try {
            u = center.subtract(ray.getHead());
        } catch (IllegalArgumentException ignored) {
            return List.of(new Intersection(this, ray.getPoint(radius)));
        }

        double tm = alignZero(u.dotProduct(ray.getDirection()));
        double dSquared = u.lengthSquared() - (tm * tm);
        double thSquared = alignZero(radiusSquared - dSquared);
        if (thSquared <= 0)
            return null;
        double th = Math.sqrt(thSquared);

        double t2 = alignZero(tm + th); // t2 > t1
        if (t2 <= 0) return null;

        double t1 = alignZero(tm - th);
        return t1 <= 0 ? List.of(new Intersection(this, ray.getPoint(t2))) : List.of(new Intersection(this, ray.getPoint(t1)), new Intersection(this, ray.getPoint(t2)));
    }
}
