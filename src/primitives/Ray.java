package primitives;

import geometries.Intersectable.Intersection;

import java.util.List;

import static primitives.Util.alignZero;
import static primitives.Util.isZero;

/**
 * This class represents a ray, which is a half-line in geometry, defined by a starting point and a direction vector.
 * The vector defining the ray is normalized upon initialization.
 */
public class Ray {

    /**
     * The starting point of the ray
     */
    private final Point head;

    /**
     * A small value used to adjust the starting point of the ray to avoid numerical issues
     */
    private static final double DELTA = 0.1;

    /**
     * The direction vector of the ray
     */
    private final Vector direction;

    /**
     * Constructor to initialize a ray with a given point and direction vector.
     *
     * @param p         The starting point of the ray.
     * @param direction The direction vector of the ray.
     */
    public Ray(Point p, Vector direction) {
        this.head = p;
        this.direction = direction.normalize();
    }

    /**
     * Constructor to initialize a ray with a given point, direction vector, and normal vector.
     *
     * @param p         The starting point of the ray.
     * @param direction The direction vector of the ray.
     * @param normal    The normal vector to adjust the starting point.
     */
    public Ray(Point p, Vector direction, Vector normal) {
        if (isZero(direction.dotProduct(normal))) {
            this.head = p;
        } else {
            Vector espVector = normal.scale(direction.dotProduct(normal) > 0 ? DELTA : -DELTA);
            this.head = p.add(espVector);
        }
        this.direction = direction.normalize();
    }

    /**
     * Returns the starting point of the ray.
     *
     * @return The starting point of the ray.
     */
    public Point getHead() {
        return head;
    }

    /**
     * Returns the direction vector of the ray.
     *
     * @return The direction vector of the ray.
     */
    public Vector getDirection() {
        return direction;
    }

    /**
     * Returns a point on the ray at a given distance from the starting point.
     *
     * @param t The distance from the starting point.
     * @return A point on the ray at the specified distance.
     */
    public Point getPoint(double t) {
        try {
            return head.add(direction.scale(t));
        } catch (IllegalArgumentException ignored) {
            return head;
        }
    }

    /**
     * Finds the closest intersection to the ray from a list of points.
     *
     * @param list The list of intersections to check.
     * @return The closest intersection to the ray from the list.
     */
    public Intersection findClosestIntersection(List<Intersection> list) {
        if (list == null) return null;

        Intersection closestIntersection = null;
        double minDistance = Double.POSITIVE_INFINITY;

        for (Intersection intersection : list) {
            double distance = head.distanceSquared(intersection.point);
            if (distance < minDistance) {
                minDistance = distance;
                closestIntersection = intersection;
            }
        }
        return closestIntersection;
    }

    /**
     * Finds the closest point from a list of points to the ray.
     *
     * @param points The list of points to check.
     * @return The closest point to the ray from the list.
     */
    public Point findClosestPoint(List<Point> points) {
        return points == null ? null
                : findClosestIntersection(points.stream().map(p -> new Intersection(null, p)).toList()).point;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        return (obj instanceof Ray other) &&
                this.head.equals(other.head) &&
                this.direction.equals(other.direction);
    }

    @Override
    public String toString() {
        return "Ray(" + head + ", " + direction + ")";
    }

}
