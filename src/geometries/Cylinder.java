package geometries;

import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

import static primitives.Util.alignZero;

/**
 * This class represents a cylinder in 3D space, defined by a height and a central axis (ray).
 */
public class Cylinder extends Tube {


    /**
     * The height of the cylinder
     */
    private final double height;
    /**
     * The bottom base of the cylinder
     */
    private final Plane bottomBase;
    /**
     * The top base of the cylinder
     */
    private final Plane topBase;


    /**
     * Constructor that creates a cylinder from a height and an axis (ray) and a radius.
     *
     * @param height The height of the cylinder.
     * @param radius The radius of the cylinder.
     * @param axis   The central axis of the cylinder.
     * @throws IllegalArgumentException If the height is less than or equal to zero.
     */
    public Cylinder(double height, double radius, Ray axis) {
        super(radius, axis);
        if (alignZero(height) <= 0) {
            throw new IllegalArgumentException("The height must be greater than zero.");
        }
        this.height = height;
        Vector dir = axis.getDirection();
        bottomBase = new Plane(axis.getHead(), dir);
        topBase = new Plane(axis.getPoint(height), dir);
    }

    @Override
    public Vector getNormal(Point point) {
        // Get the direction vector of the axis and base point
        Vector dir = axis.getDirection();
        Point base = axis.getHead();

        // Check if the point is at the center of the bottom base
        if (point.equals(base)) {
            return dir.scale(-1); // Normal is opposite to the direction of the axis for bottom center
        }

        // Check if the point is at the center of the top base
        Point upperBase = base.add(dir.scale(height));
        if (point.equals(upperBase)) {
            return dir; // Normal points in the direction of the axis for top center
        }

        // Calculate projection (t) of the point onto the axis
        double t = alignZero(dir.dotProduct(point.subtract(base)));

        // Check if the point is on the bottom base
        if (t == 0) {
            return dir.scale(-1); // Normal points opposite to the axis at the bottom base
        }

        // Check if the point is on the top base
        if (alignZero(t - height) == 0) {
            return dir; // Normal points in the same direction as the axis at the top base
        }

        // Point is on the curved surface
        return point.subtract(axis.getPoint(t)).normalize(); // Normal is perpendicular to the curved surface
    }

    @Override
    public List<Point> findIntersections(Ray ray) {
        List<Point> intersections = new LinkedList<>();
        Vector dir = axis.getDirection();
        Point base = axis.getHead();

        try {
            var temp = dir.crossProduct(ray.getDirection());
            List<Point> infiniteCylinderIntersections = super.findIntersections(ray);
            if (infiniteCylinderIntersections != null) {
                for (Point intersection : infiniteCylinderIntersections) {
                    double t = alignZero(dir.dotProduct(intersection.subtract(base)));
                    if (t > 0d && alignZero(t - height) < 0d)
                        intersections.add(intersection);
                }
            }
            // Return intersections if there are exactly 2 (so they are on the sides of the cylinder)
            if (intersections.size() == 2) return intersections;
        } catch (IllegalArgumentException ignored) {
            List<Point> bottomBaseIntersections = bottomBase.findIntersections(ray);
            if (bottomBaseIntersections != null) {
                Point point = bottomBaseIntersections.getFirst();
                if (!base.equals(point) && base.subtract(point).lengthSquared() >= radiusSquared)
                    return null;
                else
                    intersections.add(point);
            }
            List<Point> topBaseIntersections = topBase.findIntersections(ray);
            if (topBaseIntersections != null) {
                Point point = topBaseIntersections.getFirst();
                intersections.add(point);
            }
            if (intersections.isEmpty()) return null;
            intersections.sort(Comparator.comparingDouble(point -> point.distanceSquared(ray.getHead())));
            return intersections;
        }

        // Find intersections with the bottom base
        List<Point> bottomBaseIntersections = bottomBase.findIntersections(ray);
        if (bottomBaseIntersections != null) {
            Point point = bottomBaseIntersections.getFirst();
            if (base.distanceSquared(point) <= radiusSquared)
                intersections.add(point);
        }
        // Find intersections with the top base
        List<Point> topBaseIntersections = topBase.findIntersections(ray);
        if (topBaseIntersections != null) {
            Point point = topBaseIntersections.getFirst();
            if (axis.getPoint(height).distanceSquared(point) <= radiusSquared)
                intersections.add(point);
        }

        if (intersections.isEmpty()) return null;
        intersections.sort(Comparator.comparingDouble(point -> point.distanceSquared(ray.getHead())));
        return intersections;
    }
}
