package geometries;

import primitives.Ray;

import java.util.List;

import static primitives.Util.alignZero;

/**
 * RadialGeometry class represents a geometric shape that has a radius.
 */
public abstract class RadialGeometry extends Geometry {

    /**
     * The radius of the radial geometry
     */
    protected final double radius;

    /**
     * The square of the radius of the radial geometry
     */
    protected final double radiusSquared;

    /**
     * RadialGeometry constructor that initializes the radius.
     *
     * @param radius the radius of the geometry
     */
    public RadialGeometry(double radius) {
        if (alignZero(radius) <= 0)
            throw new IllegalArgumentException("Radius must be positive");
        this.radius = radius;
        this.radiusSquared = radius * radius;
    }

    /**
     * Gets intersections for a radial geometry
     *
     * @param ray intersecting ray
     * @param tm  the middle of the chord
     * @param th  half the size of the chord - must be positive
     * @return the list of Intersection's
     */
    protected List<Intersection> getRadialIntersections(Ray ray, double tm, double th) {
        double t2 = alignZero(tm + th); // t2 > t1
        if (t2 <= 0) return null;

        double t1 = alignZero(tm - th);
        return t1 <= 0 ? List.of(new Intersection(this, ray.getPoint(t2)))
                : List.of(new Intersection(this, ray.getPoint(t1)), new Intersection(this, ray.getPoint(t2)));
    }

}
