package geometries;

import primitives.*;
import primitives.Vector;

import java.util.*;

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
    protected List<Intersection> calculateIntersectionsHelper(Ray ray) {
        List<Intersection> intersections = new LinkedList<>();
        Vector dir = axis.getDirection();
        Point base = axis.getHead();

        try {
            List<Intersection> infiniteCylinderIntersections = super.calculateIntersectionsHelper(ray);
            if (infiniteCylinderIntersections != null) {
                for (Intersection intersection : infiniteCylinderIntersections) {
                    double t = alignZero(dir.dotProduct(intersection.point.subtract(base)));
                    if (t > 0d && alignZero(t - height) < 0d)
                        intersections.add(new Intersection(this, intersection.point));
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
                    intersections.add(new Intersection(this, point));
            }
            List<Point> topBaseIntersections = topBase.findIntersections(ray);
            if (topBaseIntersections != null) {
                Point point = topBaseIntersections.getFirst();
                intersections.add(new Intersection(this, point));
            }
            if (intersections.isEmpty()) return null;
            intersections.sort(Comparator.comparingDouble(intersection -> intersection.point.distanceSquared(ray.getHead())));
            return intersections;
        }

        // Find intersections with the bottom base
        List<Point> bottomBaseIntersections = bottomBase.findIntersections(ray);
        if (bottomBaseIntersections != null) {
            Point point = bottomBaseIntersections.getFirst();
            if (base.distanceSquared(point) <= radiusSquared)
                intersections.add(new Intersection(this, point));
        }
        // Find intersections with the top base
        List<Point> topBaseIntersections = topBase.findIntersections(ray);
        if (topBaseIntersections != null) {
            Point point = topBaseIntersections.getFirst();
            if (axis.getPoint(height).distanceSquared(point) <= radiusSquared)
                intersections.add(new Intersection(this, point));
        }

        if (intersections.isEmpty()) return null;

        // if the ray is tangent to the cylinder
        if (intersections.size() == 2 && axis.getHead().distanceSquared(intersections.get(0).point) == radius * radius &&
                axis.getPoint(height).distanceSquared(intersections.get(1).point) == radius * radius) {
            Vector v = intersections.get(1).point.subtract(intersections.get(0).point);
            if (v.normalize().equals(axis.getDirection()) || v.normalize().equals(axis.getDirection().scale(-1d)))
                return null;
        }

        intersections.sort(Comparator.comparingDouble(intersection -> intersection.point.distanceSquared(ray.getHead())));
        return intersections;
    }

    @Override
    protected AABB setBoundingBox() {
        Point minPoint = new Point(
                Math.min(axis.getHead().getX(), axis.getPoint(height).getX()) - radius,
                Math.min(axis.getHead().getY(), axis.getPoint(height).getY()) - radius,
                Math.min(axis.getHead().getZ(), axis.getPoint(height).getZ()) - radius
        );
        Point maxPoint = new Point(
                Math.max(axis.getHead().getX(), axis.getPoint(height).getX()) + radius,
                Math.max(axis.getHead().getY(), axis.getPoint(height).getY()) + radius,
                Math.max(axis.getHead().getZ(), axis.getPoint(height).getZ()) + radius
        );

        this.boundingBox = new AABB(minPoint, maxPoint);
        return boundingBox;
    }

    @Override
    public boolean isInfinite() {
        return false;
    }
}
