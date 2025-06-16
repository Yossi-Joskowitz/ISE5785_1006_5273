package renderer;

import geometries.Intersectable.Intersection;
import lighting.LightSource;
import lighting.SpotLight;
import primitives.*;
import scene.Scene;

import java.util.List;

import static primitives.Util.*;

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

    /**
     * The maximum recursion level for color calculation.
     */
    private static final int MAX_CALC_COLOR_LEVEL = 10;

    /**
     * The minimum value for color calculation.
     */
    protected static final double MIN_CALC_COLOR_K = 0.001;

    /**
     * The minimum value for color calculation.
     */
    protected static final Double3 INITIAL_K = Double3.ONE;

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
     * Sets the light sample for the intersection.
     *
     * @param intersection The intersection to set the light sample for.
     * @param lightSource  The light source to set.
     * @param samplePoint  The sample point from the light source.
     * @return True if both of the dot product have the same sign.
     */
    public boolean setLightSample(Intersection intersection, LightSource lightSource, Point samplePoint) {
        intersection.light = lightSource;
        intersection.l = intersection.point.subtract(samplePoint).normalize();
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

    /**
     * Checks if the intersection is unshaded.
     *
     * @param intersection The intersection to check.
     * @return True if the intersection is unshaded, false otherwise.
     */
    @SuppressWarnings("unused")
    private boolean unshaded(Intersection intersection) {
        Ray ray = new Ray(intersection.point, intersection.l.scale(-1), intersection.normal);
        List<Intersection> intersections = scene.geometries.calculateIntersections(ray);
        if (intersections == null)
            return true;
        double distance = intersection.light.getDistance(intersection.point);
        for (Intersection i : intersections) {
            if (i.point.distance(intersection.point) < distance && i.material.kT.lowerThan(MIN_CALC_COLOR_K))
                return false;
        }
        return true;
    }

    /**
     * Calculates the transparency at a given intersection.
     *
     * @param intersection The intersection at which to calculate the transparency.
     * @return The transparency at the given intersection.
     */
    private Double3 transparency(Intersection intersection) {
        Ray ray = new Ray(intersection.point, intersection.l.scale(-1), intersection.normal);
        List<Intersection> intersections = findIntersections(ray);
        Double3 ktr = INITIAL_K;
        if (intersections == null)
            return ktr;
        double distance = intersection.light.getDistance(intersection.point);

        for (Intersection i : intersections) {
            if (i.point.distance(intersection.point) < distance) {
                if (ktr.lowerThan(MIN_CALC_COLOR_K))
                    return Double3.ZERO;
                ktr = ktr.product(i.material.kT);
            }
        }
        return ktr;
    }

    /**
     * Calculates the color of the local effects at a given intersection.
     *
     * @param intersection The intersection at which to calculate the color.
     * @param k            The reflection coefficient.
     * @return The color of the local effects at the given intersection.
     */
    private Color calcColorLocalEffects(Intersection intersection, Double3 k) {
        Color color = intersection.geometry.getEmission();
        Double3 ktr = null;
        for (LightSource lightSource : scene.lights) {
            if (isZero(lightSource.getSizeOfLight()) || lightSource.getNumOfSamples() <= 1) {
                if (setLightSource(intersection, lightSource)) {
                    ktr = transparency(intersection);
                }
            } else {
                ktr = Double3.ZERO;
                int count = 0;
                Blackboard blackboard = new Blackboard(lightSource.getPosition(),
                        lightSource instanceof SpotLight ? ((SpotLight) lightSource).getDirection() :
                                lightSource.getL(intersection.point).scale(-1)
                        , lightSource.getSizeOfLight(), true);
                for (Point p : blackboard.generateSamplePoints(lightSource.getNumOfSamples())) {
                    if (setLightSample(intersection, lightSource, p)) {
                        ktr = ktr.add(transparency(intersection));
                        count++;
                    }
                }

                ktr = count > 0 ? ktr.reduce(count) : Double3.ZERO;
            }
            if (ktr != null && ktr.product(k).greaterThan(MIN_CALC_COLOR_K))
                color = color.add(lightSource.getIntensity(intersection.point).scale(ktr).scale(calcDiffusive(intersection)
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
    protected Color calcColor(Intersection intersection, Ray ray) {
        return preprocessIntersection(intersection, ray.getDirection()) ?
                calcColor(intersection, MAX_CALC_COLOR_LEVEL, INITIAL_K)
                        .add(scene.ambientLight.getIntensity().scale(intersection.material.kA))
                : Color.BLACK;
    }

    /**
     * Calculates the color at a given intersection in the scene.
     *
     * @param intersection The intersection at which to calculate the color.
     * @param level        The recursion level.
     * @param k            The reflection coefficient.
     * @return The color at the given intersection.
     */
    private Color calcColor(Intersection intersection, int level, Double3 k) {
        Color color = calcColorLocalEffects(intersection, k);
        return 1 == level ? color : color.add(calcGlobalEffects(intersection, level, k));
    }

    /**
     * Calculates the global effects at a given intersection.
     *
     * @param intersection The intersection at which to calculate the global effects.
     * @param level        The recursion level.
     * @param k            The reflection coefficient.
     * @return The color of the global effects at the given intersection.
     */
    private Color calcGlobalEffects(Intersection intersection, int level, Double3 k) {
        return calcGlobalEffect(constructRefractedRay(intersection), level, k, intersection.material.kT)
                .add(calcGlobalEffect(constructReflectedRay(intersection), level, k, intersection.material.kR));
    }

    /**
     * Finds all intersections of a ray with the geometries.
     *
     * @param ray The ray to check for intersections.
     * @return A list of intersections, or an empty list if there are no intersections.
     */
    protected List<Intersection> findIntersections(Ray ray) {
        return scene.geometries.calculateIntersections(ray);
    }

    /**
     * Finds the closest intersection of a ray with the geometries in the scene.
     *
     * @param ray The ray to check for intersections.
     * @return The closest intersection, or null if there are no intersections.
     */
    protected Intersection findClosestIntersection(Ray ray) {
        var intersections = findIntersections(ray);
        return ray.findClosestIntersection(intersections);
    }

    /**
     * Calculates the global effect of a ray at a given intersection.
     *
     * @param ray   The ray to check for intersections.
     * @param level The recursion level.
     * @param k     The reflection coefficient.
     * @param kx    The transparency coefficient.
     * @return The color of the global effect at the given intersection.
     */
    private Color calcGlobalEffect(Ray ray, int level, Double3 k, Double3 kx) {
        Double3 kkx = k.product(kx);
        if (kkx.lowerThan(MIN_CALC_COLOR_K)) return Color.BLACK;
        Intersection intersection = findClosestIntersection(ray);
        if (intersection == null) return scene.background.scale(kx);
        return preprocessIntersection(intersection, ray.getDirection())
                ? calcColor(intersection, level - 1, kkx).scale(kx) : Color.BLACK;
    }

    /**
     * Constructs a refracted ray from the given intersection.
     *
     * @param intersection The intersection at which to construct the refracted ray.
     * @return The refracted ray.
     */
    private Ray constructRefractedRay(Intersection intersection) {
        return new Ray(intersection.point, intersection.v, intersection.normal);
    }

    /**
     * Constructs a reflected ray from the given intersection.
     *
     * @param intersection The intersection at which to construct the reflected ray.
     * @return The reflected ray.
     */
    private Ray constructReflectedRay(Intersection intersection) {
        return new Ray(intersection.point, intersection.v.subtract(intersection.normal.scale(2 * intersection.vNormal)),
                intersection.normal);
    }

    @Override
    public Color traceRay(Ray ray) {
        var intersection = findClosestIntersection(ray);
        return intersection == null ? scene.background : calcColor(intersection, ray);
    }
}
