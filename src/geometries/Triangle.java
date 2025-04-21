package geometries;

import primitives.*;

import java.util.List;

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
        return null;
    }
}
