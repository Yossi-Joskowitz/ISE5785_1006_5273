package geometries;

import primitives.*;

import java.util.List;

import static primitives.Util.alignZero;

/**
 * This class represents a triangle, which is a polygon with exactly three vertices.
 * A triangle is a special case of a polygon.
 */
public class Triangle extends Polygon {
    /**
     * Constructor that creates a triangle from three points.
     *
     * @param p1 The first point of the triangle.
     * @param p2 The second point of the triangle.
     * @param p3 The third point of the triangle.
     * @throws IllegalArgumentException If the points do not form a valid triangle.
     */
    public Triangle(Point p1, Point p2, Point p3) {
        super(p1, p2, p3);
    }


    @Override
    public List<Point> findIntersections(Ray ray) {

        List<Point> planeIntersections = plane.findIntersections(ray);
        if (planeIntersections == null) {
            return null;
        }

        Point p0 = ray.getHead();
        Vector v = ray.getDirection();
        Point p = planeIntersections.getFirst();

        Point p1 = vertices.get(0);
        Point p2 = vertices.get(1);
        Point p3 = vertices.get(2);

        Vector v1p = p1.subtract(p0);
        Vector v2p = p2.subtract(p0);
        Vector v3p = p3.subtract(p0);

        Vector n1 = v1p.crossProduct(v2p).normalize();
        Vector n2 = v2p.crossProduct(v3p).normalize();
        Vector n3 = v3p.crossProduct(v1p).normalize();

        double sign1 = alignZero(v.dotProduct(n1));
        double sign2 = alignZero(v.dotProduct(n2));
        double sign3 = alignZero(v.dotProduct(n3));

        return ((sign1 > 0 && sign2 > 0 && sign3 > 0) ||
                (sign1 < 0 && sign2 < 0 && sign3 < 0)) ? List.of(p) : null;
    }
}
