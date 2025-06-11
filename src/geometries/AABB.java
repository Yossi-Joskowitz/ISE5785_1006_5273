package geometries;

import primitives.*;

import static primitives.Util.isZero;

/**
 * A class representing an Axis-Aligned Bounding Box (AABB).
 */
public class AABB {
    /**
     * The minimum point of the AABB lower-left-back corner.
     */
    private final Point min;
    /**
     * The maximum point of the AABB upper-right-front corner.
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
        if (other == null) {
            return this;
        }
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
            double o, d, minVal, maxVal;

            switch (i) {
                case 0:
                    o = Head.getX();
                    d = dir.getX();
                    minVal = min.getX();
                    maxVal = max.getX();
                    break;
                case 1:
                    o = Head.getY();
                    d = dir.getY();
                    minVal = min.getY();
                    maxVal = max.getY();
                    break;
                case 2:
                    o = Head.getZ();
                    d = dir.getZ();
                    minVal = min.getZ();
                    maxVal = max.getZ();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid coordinate index: " + i);
            }

            if (isZero(d)) {
                if (o < minVal || o > maxVal)
                    return false;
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

    public Point clamp(Point p) {
        double x = clamp(p.getX(), min.getX(), max.getX());
        double y = clamp(p.getY(), min.getY(), max.getY());
        double z = clamp(p.getZ(), min.getZ(), max.getZ());
        return new Point(x, y, z);
    }

    private double clamp(double val, double minVal, double maxVal) {
        if (val < minVal) return minVal;    // אם val קטן מדי - מחזיר מינימום
        if (val > maxVal) return maxVal;    // אם val גדול מדי - מחזיר מקסימום
        return val;                         // אחרת מחזיר את val כפי שהוא
    }

}
