package renderer;

import geometries.Intersectable.Intersection;
import lighting.LightSource;
import primitives.Color;
import primitives.Double3;
import primitives.Ray;
import primitives.Vector;
import scene.Scene;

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
        return alignZero(intersection.vNormal * intersection.lNormal) > 0;
    }


    /**
     * Calculates the diffuse reflection at a given intersection.
     *
     * @param intersection The intersection at which to calculate the diffuse reflection.
     * @return The diffuse reflection at the given intersection.
     */
    private Double3 calcDiffusive(Intersection intersection) {
        return intersection.geometry.getMaterial().kD
                .scale(Math.abs(intersection.lNormal));
    }

    /**
     * Calculates the specular reflection at a given intersection.
     *
     * @param intersection The intersection at which to calculate the specular reflection.
     * @return The specular reflection at the given intersection.
     */
    private Double3 calcSpecular(Intersection intersection) {

        double d = alignZero(intersection.v.scale(-1d).
                dotProduct(intersection.l.subtract(intersection.normal.scale(-2 * intersection.lNormal))));
        return d > 0 ? intersection.geometry.getMaterial().kS
                .scale(Math.pow(d, intersection.geometry.getMaterial().nSh))
                : Double3.ZERO;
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
            if (!setLightSource(intersection, lightSource))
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
                scene.ambientLight.getIntensity().scale(intersection.geometry.getMaterial().kA)
                        .add(calcColorLocalEffects(intersection))
                : Color.BLACK;
    }


    @Override
    public Color traceRay(Ray ray) {
        var intersections = scene.geometries.calculateIntersections(ray);
        return intersections == null ? scene.background : calcColor(ray.findClosestIntersection(intersections), ray);
    }
}
