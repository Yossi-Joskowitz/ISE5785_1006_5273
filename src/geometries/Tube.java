package geometries;

import primitives.*;

import java.util.ArrayList;
import java.util.List;

import static primitives.Util.*;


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
        return isZero(t) ? point.subtract(axis.getHead()).normalize() :
                point.subtract(axis.getHead().add(axis.getDirection().scale(t))).normalize();

    }

    @Override
    public List<Point> findIntersections(Ray ray) {
//        Point p0 = ray.getHead();
//        Vector v = ray.getDirection();
//        Point center = axis.getHead();
//        Vector va = axis.getDirection();
//
//        Vector deltaP;
//        try {
//            deltaP = center.subtract(p0);
//        } catch (IllegalArgumentException e) {
//            // אם הקרן יוצאת מראש הציר
//            deltaP = new Vector(0, 0, 0);
//        }
//
//        // החלק של וקטור הקרן שהוא בניצב לכיוון הציר
//        Vector vMinusVaV = v.subtract(va.scale(v.dotProduct(va)));
//
//        // החלק של deltaP שהוא בניצב לכיוון הציר
//        Vector deltaPMinusVaDeltaP = deltaP.subtract(va.scale(deltaP.dotProduct(va)));
//
//        double a = alignZero(vMinusVaV.lengthSquared());
//        double b = alignZero(2 * vMinusVaV.dotProduct(deltaPMinusVaDeltaP));
//        double c = alignZero(deltaPMinusVaDeltaP.lengthSquared() - radius * radius);
//
//        // אם a==0 זה אומר שהקרן מקבילה לציר
//        if (isZero(a)) {
//            if (isZero(b)) {
//                // הקרן מקבילה וגם deltaP מאונך => אין חיתוך
//                return null;
//            }
//            double t = alignZero(-c / b);
//            if (t > 0) {
//                return List.of(ray.getPoint(t));
//            }
//            return null;
//        }
//
//        double discriminant = alignZero(b * b - 4 * a * c);
//
//        if (discriminant < 0) {
//            return null; // אין פתרונות
//        }
//
//        double sqrtDiscriminant = Math.sqrt(discriminant);
//
//        double t1 = alignZero((-b + sqrtDiscriminant) / (2 * a));
//        double t2 = alignZero((-b - sqrtDiscriminant) / (2 * a));
//
//        List<Point> points = new ArrayList<>();
//
//        if (t1 > 0) {
//            points.add(ray.getPoint(t1));
//        }
//        if (t2 > 0) {
//            points.add(ray.getPoint(t2));
//        }
//
//        return points.isEmpty() ? null : points;
            return null;
        }


    }
