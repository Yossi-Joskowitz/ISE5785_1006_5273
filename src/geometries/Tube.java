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
    public List<Point> findIntersections(Ray ray) {

        Vector vAxis = axis.getDirection();
        Vector v = ray.getDirection();
        Vector deltaP;

        try {
            deltaP = ray.getHead().subtract(axis.getHead());
        } catch (IllegalArgumentException e) {
            deltaP = null;
        }

        double a, b, c;

        a = v.lengthSquared() - Math.pow(v.dotProduct(vAxis), 2);

        if (deltaP == null) {
            b = 0;
            c = -radius * radius;
        } else {
            b = 2 * (v.dotProduct(deltaP) - (v.dotProduct(vAxis) * deltaP.dotProduct(vAxis)));
            c = deltaP.lengthSquared() - Math.pow(deltaP.dotProduct(vAxis), 2) - radius * radius;
        }

        double discriminant = alignZero(b * b - 4 * a * c);

        if (discriminant <= 0) {
            return null;
        }

        double sqrtDiscriminant = Math.sqrt(discriminant);

        double t1 = alignZero((-b - sqrtDiscriminant) / (2d * a));
        double t2 = alignZero((-b + sqrtDiscriminant) / (2d * a));


        if (t1 > 0d && t2 > 0d)
            return List.of(ray.getPoint(t1), ray.getPoint(t2));
        if (t1 > 0d)
            return List.of(ray.getPoint(t1));
        if (t2 > 0d)
            return List.of(ray.getPoint(t2));
        return null;
        
    }
}
