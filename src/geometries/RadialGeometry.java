package geometries;

import primitives.*;

/**
 * RadialGeometry class represents a geometric shape that has a radius.
 */
public abstract class RadialGeometry extends Geometry {

    /** The radius of the radial geometry */
    protected final double radius;

    /**
     * RadialGeometry constructor that initializes the radius.
     * @param radius the radius of the geometry
     */
    public RadialGeometry(double radius) {
        if (radius <= 0)
            throw new IllegalArgumentException("Radius must be positive");
        this.radius = radius;
    }

}
