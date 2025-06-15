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
    protected List<Intersection> calculateIntersectionsHelper(Ray ray) {
        Vector u;
        try {
            u = center.subtract(ray.getHead());
        } catch (IllegalArgumentException ignored) {
            return List.of(new Intersection(this, ray.getPoint(radius)));
        }

        double tm = alignZero(u.dotProduct(ray.getDirection()));
        double dSquared = u.lengthSquared() - (tm * tm);
        double thSquared = alignZero(radiusSquared - dSquared);
        if (thSquared <= 0) return null;
        double th = Math.sqrt(thSquared);

        return getRadialIntersections(ray, tm, th);
    }

    @Override
    protected AABB setBoundingBox() {
        Point minPoint = new Point(
                center.getX() - radius,
                center.getY() - radius,
                center.getZ() - radius
        );
        Point maxPoint = new Point(
                center.getX() + radius,
                center.getY() + radius,
                center.getZ() + radius
        );

        this.boundingBox = new AABB(minPoint, maxPoint);
        return this.boundingBox;
    }
}
