package geometries;

import primitives.*;

/**
 * A class representing an Axis-Aligned Bounding Box (AABB).
 */
public class AABB {
    /**
     * The minimum point of the AABB.
     */
    private final Point min;
    /**
     * The maximum point of the AABB.
     */
    private final Point max;

    /**
     * Constructs an AABB with the specified minimum and maximum points.
     *
     * @param min The minimum point of the AABB.
     * @param max The maximum point of the AABB.
     */
    public AABB(Point min, Point max) {
        this.min = min;
        this.max = max;
    }

    /**
     * Gets the minimum point of the AABB.
     *
     * @return The minimum point of the AABB.
     */
    public Point getMin() {
        return min;
    }

    /**
     * Gets the maximum point of the AABB.
     *
     * @return The maximum point of the AABB.
     */
    public Point getMax() {
        return max;
    }

    /**
     * Merges this AABB with another AABB to create a new AABB that encompasses both.
     *
     * @param other The other AABB to merge with this one.
     * @return A new AABB that is the result of merging this AABB with the other AABB.
     */
    public AABB merge(AABB other) {
        double xMin = Math.min(this.min.getX(), other.min.getX());
        double yMin = Math.min(this.min.getY(), other.min.getY());
        double zMin = Math.min(this.min.getZ(), other.min.getZ());

        double xMax = Math.max(this.max.getX(), other.max.getX());
        double yMax = Math.max(this.max.getY(), other.max.getY());
        double zMax = Math.max(this.max.getZ(), other.max.getZ());

        return new AABB(new Point(xMin, yMin, zMin), new Point(xMax, yMax, zMax));
    }

    /**
     * Checks if this AABB intersects with a given ray.
     *
     * @param ray The ray to check for intersection with this AABB.
     * @return True if the ray intersects with the AABB, false otherwise.
     */
    public boolean intersects(Ray ray) {
        double tMin = Double.NEGATIVE_INFINITY;
        double tMax = Double.POSITIVE_INFINITY;

        Vector dir = ray.getDirection();
        Point Head = ray.getHead();

        for (int i = 0; i < 3; i++) {
            double o = Head.coord(i);
            double d = dir.coord(i);
            double minVal = min.coord(i);
            double maxVal = max.coord(i);

            if (d == 0) {
                if (o < minVal || o > maxVal)
                    return false; // הקרן מקבילה לציר ומחוץ לתיבה
            } else {
                double t1 = (minVal - o) / d;
                double t2 = (maxVal - o) / d;

                if (t1 > t2) {
                    double tmp = t1;
                    t1 = t2;
                    t2 = tmp;
                }

                tMin = Math.max(tMin, t1);
                tMax = Math.min(tMax, t2);

                if (tMin > tMax)
                    return false;
            }
        }

        return true;
    }
}
