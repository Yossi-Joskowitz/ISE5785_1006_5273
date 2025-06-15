package geometries;

import lighting.LightSource;
import primitives.*;

import java.util.List;

/**
 * This class responsible for the intersection points
 */
public abstract class Intersectable {

    /**
     * The bounding box of the geometry.
     */
    protected AABB boundingBox = null;

    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    Intersectable() {
    }

    /**
     * This method checks if the geometry is infinite.
     *
     * @return false by default, indicating that the geometry is not infinite.
     */
    public boolean isInfinite() {
        return false;
    }

    /**
     * A static inner class that represents an intersection on a geometry.
     */
    public static class Intersection {
        /**
         * The geometry that was intersected.
         */
        public final Geometry geometry;

        /**
         * The point of intersection.
         */
        public final Point point;

        /**
         * The material of the geometry.
         */
        public final Material material;

        /**
         * The normal vector at the intersection point.
         */
        public Vector normal;

        /**
         * The direction vector of the ray that intersects the geometry.
         */
        public Vector v;

        /**
         * The dot product of the ray direction and the surface normal.
         */
        public double vNormal;

        /**
         * The light source.
         */
        public LightSource light;

        /**
         * The vector from the intersection point to the light source.
         */
        public Vector l;

        /**
         * The dot product of the light direction and the surface normal.
         */
        public double lNormal;

        /**
         * Constructor that initializes the intersection with a geometry and a point.
         *
         * @param geometry The geometry that was intersected.
         * @param point    The point of intersection.
         */
        public Intersection(Geometry geometry, Point point) {
            this.geometry = geometry;
            this.point = point;
            this.material = geometry != null ? geometry.getMaterial() : null;
        }

        @Override
        public String toString() {
            return "Intersection{" + geometry + ',' + point + '}';
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            return (obj instanceof Intersection intersection)
                    && (geometry == intersection.geometry) && point.equals(intersection.point);
        }
    }

    /**
     * This method calculates the intersections
     *
     * @param ray The ray to check for intersections.
     * @return A list of intersection, or null if there are no intersections.
     */
    protected abstract List<Intersection> calculateIntersectionsHelper(Ray ray);

    /**
     * This method returns a list of intersection points between a ray and the geometry.
     *
     * @param ray The ray to check for intersections.
     * @return A list of intersection points, or null if there are no intersections.
     */
    final public List<Intersection> calculateIntersections(Ray ray) {
        return calculateIntersectionsHelper(ray);
    }

    /**
     * This method returns a list of intersection points between a ray and the geometry.
     *
     * @param ray The ray to check for intersections.
     * @return A list of intersection points, or null if there are no intersections.
     */
    public final List<Point> findIntersections(Ray ray) {
        var list = calculateIntersections(ray);
        return list == null ? null : list.stream().map(intersection -> intersection.point).toList();
    }

    /**
     * Gets the bounding box of the geometry.
     *
     * @return The bounding box of the geometry.
     */
    public AABB getBoundingBox() {
        return boundingBox == null ? setBoundingBox() : boundingBox;
    }

    /**
     * Sets the bounding box of the geometry.
     *
     * @return The bounding box of the geometry.
     */
    protected abstract AABB setBoundingBox();

}