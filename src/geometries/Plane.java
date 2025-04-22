package geometries;

import primitives.*;

import java.util.List;

import static primitives.Util.*;

/**
 * Plane class represents a two-dimensional plane in 3D space.
 */
public class Plane extends Geometry {

    /**
     * A point on the plane
     */
    private final Point point;

    /**
     * The normal vector to the plane
     */
    private final Vector normal;

    /**
     * Plane constructor that defines the plane using three points.
     *
     * @param p1 the first point on the plane
     * @param p2 the second point on the plane
     * @param p3 the third point on the plane
     * @throws IllegalArgumentException if the points are collinear
     */
    public Plane(Point p1, Point p2, Point p3) {
        Vector v1 = p2.subtract(p1);
        Vector v2 = p3.subtract(p1);
        Vector n = v1.crossProduct(v2);

        this.point = p1;
        this.normal = n.normalize();
    }

    /**
     * Plane constructor that defines the plane using a point and a normal vector.
     *
     * @param point  the point on the plane
     * @param normal the normal vector to the plane (can be non-normalized, but will be normalized)
     */
    public Plane(Point point, Vector normal) {
        this.normal = normal.normalize();
        this.point = point;
    }


    @Override
    public Vector getNormal(Point point) {
        return normal;
    }


    @Override
    public List<Point> findIntersections(Ray ray) {
        Point p0 = ray.getHead();
        Vector v = ray.getDirection();

        if (p0.equals(point)) {
            return null;
        }

        double numerator = alignZero(normal.dotProduct(point.subtract(p0)));
        double denominator = normal.dotProduct(v);

        // if denominator is 0 → the ray is parallel to the plane
        if (isZero(denominator)) {
            return null;
        }

        double t = alignZero(numerator / denominator);

        return t <= 0 ?  null :  List.of(p0.add(v.scale(t)));
    }
}
