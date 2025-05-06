package primitives;

import java.util.List;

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
     * Finds the closest point to the ray from a list of points.
     *
     * @param lis The list of points to check.
     * @return The closest point to the ray from the list.
     */
    public Point findClosestPoint(List<Point> lis) {

        if (lis == null || lis.isEmpty()) return null;

        Point closestPoint = null;
        double minDistance = Double.MAX_VALUE;

        for (Point p : lis) {
            double distance = head.distanceSquared(p);
            if (distance < minDistance) {
                minDistance = distance;
                closestPoint = p;
            }
        }
        return closestPoint;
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
