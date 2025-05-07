package renderer;

import primitives.Color;
import primitives.Point;
import primitives.Ray;
import scene.Scene;

import java.util.List;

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
     * Calculates the color at a given point in the scene.
     *
     * @param point The point at which to calculate the color.
     * @return The color at the given point.
     */
    private Color calcColor(Point point) {
        return scene.ambientLight.getIntensity();

    }

    @Override
    public Color traceRay(Ray ray) {
        List<Point> intersections = scene.geometries.findIntersections(ray);
        if (intersections == null || intersections.isEmpty()) {
            return scene.background;
        } else {
            return calcColor(ray.findClosestPoint(intersections));
        }
    }
}
