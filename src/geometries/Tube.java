package geometries;

import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static primitives.Util.alignZero;

/**
 * This class represents a tube in 3D space, defined by a radius and a central axis (ray).
 */
public class Tube extends RadialGeometry {

    /**
     * The ray of the tube
     */
    protected final Ray axis;

    /**
     * Constructor that creates a tube from a radius and an axis (ray).
     *
     * @param radius The radius of the tube.
     * @param axis   The central axis of the tube.
     * @throws IllegalArgumentException If the radius is less than or equal to zero.
     */
    public Tube(double radius, Ray axis) {
        super(radius);
        this.axis = axis;
    }

    @Override
    public Vector getNormal(Point point) {
        double t = axis.getDirection().dotProduct(point.subtract(axis.getHead()));
        return point.subtract(axis.getPoint(t)).normalize();
    }


    @Override
    public List<Intersection> calculateIntersectionsHelper(Ray ray) {

        Vector vAxis = axis.getDirection();
        Vector v = ray.getDirection();
        Vector deltaP;

        try {
            deltaP = ray.getHead().subtract(axis.getHead());
        } catch (IllegalArgumentException e) {
            deltaP = null;
        }

        double a, b, c;

        double vDotVAxis = v.dotProduct(vAxis);
        a = 1 - vDotVAxis * vDotVAxis; // always positive

        if (deltaP == null) {
            b = 0;
            c = -radiusSquared;
        } else {
            double deltaPDotVAxis = deltaP.dotProduct(vAxis);
            b = 2 * (v.dotProduct(deltaP) - (vDotVAxis * deltaPDotVAxis));
            c = deltaP.lengthSquared() - deltaPDotVAxis * deltaPDotVAxis - radiusSquared;
        }

        double discriminant = alignZero(b * b - 4 * a * c);
        if (discriminant <= 0) return null;
        double sqrtDiscriminant = Math.sqrt(discriminant); // always positive

        double t2 = alignZero((-b + sqrtDiscriminant) / (2d * a)); // t2 >= t1
        if (t2 <= 0) return null;

        double t1 = alignZero((-b - sqrtDiscriminant) / (2d * a));
        return t1 <= 0 ? List.of(new Intersection(this, ray.getPoint(t2))) : List.of(new Intersection(this, ray.getPoint(t1)), new Intersection(this, ray.getPoint(t2)));
    }


}
