package geometries;

import primitives.*;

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

}
