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
    protected List<Intersection> calculateIntersectionsHelper(Ray ray) {
        List<Point> planeIntersections = plane.findIntersections(ray);

        if (planeIntersections == null) return null;

        Point p0 = ray.getHead();
        Vector v = ray.getDirection();

        Vector v1p = vertices.get(0).subtract(p0);
        Vector v2p = vertices.get(1).subtract(p0);
        Vector n1 = v1p.crossProduct(v2p).normalize();
        double sign1 = alignZero(v.dotProduct(n1));
        if (sign1 == 0) return null;

        Vector v3p = vertices.get(2).subtract(p0);
        Vector n2 = v2p.crossProduct(v3p).normalize();
        double sign2 = alignZero(v.dotProduct(n2));
        if (sign1 * sign2 <= 0) return null;

        Vector n3 = v3p.crossProduct(v1p).normalize();
        double sign3 = alignZero(v.dotProduct(n3));
        if (sign1 * sign3 <= 0) return null;

        return List.of(new Intersection(this, planeIntersections.getFirst()));
    }

    @Override
    protected AABB setBoundingBox() {
        Point minPoint = new Point(
                Math.min(Math.min(vertices.get(0).getX(), vertices.get(1).getX()), vertices.get(2).getX()),
                Math.min(Math.min(vertices.get(0).getY(), vertices.get(1).getY()), vertices.get(2).getY()),
                Math.min(Math.min(vertices.get(0).getZ(), vertices.get(1).getZ()), vertices.get(2).getZ())
        );
        Point maxPoint = new Point(
                Math.max(Math.max(vertices.get(0).getX(), vertices.get(1).getX()), vertices.get(2).getX()),
                Math.max(Math.max(vertices.get(0).getY(), vertices.get(1).getY()), vertices.get(2).getY()),
                Math.max(Math.max(vertices.get(0).getZ(), vertices.get(1).getZ()), vertices.get(2).getZ())
        );

        this.boundingBox = new AABB(minPoint, maxPoint);
        return boundingBox;
    }

}
