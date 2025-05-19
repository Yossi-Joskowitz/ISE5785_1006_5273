package renderer;

import geometries.Intersectable.Intersection;
import lighting.LightSource;
import primitives.*;
import scene.Scene;

import java.util.List;

import static primitives.Util.alignZero;

/**
 * The SimpleRayTracer class is a concrete implementation of the RayTracerBase class.
 */
public class SimpleRayTracer extends RayTracerBase {

    /**
     * Constructor that creates a SimpleRayTracer object with a specified scene.
     *
     * @param scene The scene to be rendered.
     */
    public SimpleRayTracer(Scene scene) {
        super(scene);
    }

    private static final int MAX_CALC_COLOR_LEVEL = 10;
    private static final double MIN_CALC_COLOR_K = 0.001;
    private static final Double3 INITIAL_K = Double3.ONE;

    /**
     * Preprocesses the intersection by calculating the normal vector and the dot product with the ray vector.
     *
     * @param intersection The intersection to preprocess.
     * @param rayDirection The ray vector.
     * @return True if the dot product is not zero, false otherwise.
     */
    public boolean preprocessIntersection(Intersection intersection, Vector rayDirection) {
        intersection.v = rayDirection;
        intersection.normal = intersection.geometry.getNormal(intersection.point);
        intersection.vNormal = alignZero(intersection.v.dotProduct(intersection.normal));
        return intersection.vNormal != 0;
    }

    /**
     * Sets the light source for the intersection.
     *
     * @param intersection The intersection to set the light source for.
     * @param lightSource  The light source to set.
     * @return True if both of the dot product have the same sign.
     */
    public boolean setLightSource(Intersection intersection, LightSource lightSource) {
        intersection.light = lightSource;
        intersection.l = lightSource.getL(intersection.point);
        intersection.lNormal = alignZero(intersection.l.dotProduct(intersection.normal));
        return intersection.vNormal * intersection.lNormal > 0;
    }

    /**
     * Calculates the diffuse reflection at a given intersection.
     *
     * @param intersection The intersection at which to calculate the diffuse reflection.
     * @return The diffuse reflection at the given intersection.
     */
    private Double3 calcDiffusive(Intersection intersection) {
        return intersection.material.kD.scale(Math.abs(intersection.lNormal));
    }

    /**
     * Calculates the specular reflection at a given intersection.
     *
     * @param intersection The intersection at which to calculate the specular reflection.
     * @return The specular reflection at the given intersection.
     */
    private Double3 calcSpecular(Intersection intersection) {
        double minusVR = -alignZero(intersection.v
                .dotProduct(intersection.l.subtract(intersection.normal.scale(2 * intersection.lNormal))));
        return minusVR > 0 ? intersection.material.kS.scale(Math.pow(minusVR, intersection.material.nSh)) : Double3.ZERO;
    }

    private boolean unshaded(Intersection intersection) {
        Ray ray = new Ray(intersection.point, intersection.l.scale(-1), intersection.normal);
        List<Intersection> intersections = scene.geometries.calculateIntersections(ray);
        if (intersections == null)
            return true;
        double distance = intersection.light.getDistance(intersection.point);
        for (Intersection i : intersections) {
            if (i.point.distance(intersection.point) < distance)
                return false;
        }
        return true;
    }

    /**
     * Calculates the color of the local effects at a given intersection.
     *
     * @param intersection The intersection at which to calculate the color.
     * @return The color of the local effects at the given intersection.
     */
    private Color calcColorLocalEffects(Intersection intersection) {
        Color color = intersection.geometry.getEmission();
        for (LightSource lightSource : scene.lights) {
            if (!setLightSource(intersection, lightSource) || !unshaded(intersection))
                continue;
            color = color.add(lightSource.getIntensity(intersection.point).scale(calcDiffusive(intersection)
                    .add(calcSpecular(intersection))));
        }
        return color;
    }

    /**
     * Calculates the color at a given intersection in the scene.
     *
     * @param ray          The ray that intersects the geometry.
     * @param intersection The point at which to calculate the color.
     * @return The color at the given intersection.
     */
    private Color calcColor(Intersection intersection, Ray ray) {
        return preprocessIntersection(intersection, ray.getDirection()) ?
                scene.ambientLight.getIntensity().scale(intersection.material.kA)
                        .add(calcColor(intersection, MAX_CALC_COLOR_LEVEL, INITIAL_K))
                : Color.BLACK;
    }

    private Color calcColor(Intersection intersection, int level, Double3 k) {
        return calcColorLocalEffects(intersection);

    }

    private Ray constructRefractedRay(Intersection intersection) {
        return new Ray(intersection.point, intersection.l.subtract(intersection.normal.scale(2 * intersection.lNormal))
                , intersection.normal);
    }

    private Ray constructReflectedRay(Intersection intersection) {
        return new Ray(intersection.point, intersection.l, intersection.normal);
    }

    @Override
    public Color traceRay(Ray ray) {
        var intersections = scene.geometries.calculateIntersections(ray);
        return intersections == null ? scene.background : calcColor(ray.findClosestIntersection(intersections), ray);
    }
}
