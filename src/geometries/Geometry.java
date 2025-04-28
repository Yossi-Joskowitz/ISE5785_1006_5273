package geometries;

import primitives.*;

/**
 * This abstract class represents a geometric shape.
 */
public abstract class Geometry implements Intersectable {

    /**
     * Returns the normal vector of the geometry at a given point.
     *
     * @param point A point on the geometry.
     * @return The normal vector at the given point.
     */
    public abstract Vector getNormal(Point point);
}
