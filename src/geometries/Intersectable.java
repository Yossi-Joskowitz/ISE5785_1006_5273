package geometries;

import primitives.*;

import java.util.List;

/**
 * This class responsible for the intersection points
 */
public interface Intersectable {

    /**
     * This method returns a list of intersection points between a ray and the geometry.
     *
     * @param ray The ray to check for intersections.
     * @return A list of intersection points, or null if there are no intersections.
     */
    public List<Point> findIntersections(Ray ray);
}