package renderer;

import primitives.Color;
import primitives.Ray;
import scene.Scene;

/**
 * The RayTracerBase class is an abstract base class for ray tracing algorithms.
 */
public abstract class RayTracerBase {
    /**
     * The scene to be rendered.
     */
    final protected Scene scene;


    /**
     * Constructor that creates a RayTracerBase object with a specified scene.
     *
     * @param scene The scene to be rendered.
     */
    protected RayTracerBase(Scene scene) {
        this.scene = scene;
    }

    /**
     * Traces a ray through the scene and returns the color at the intersection point.
     *
     * @param ray The ray to trace.
     * @return The color at the intersection point.
     */
    public abstract Color traceRay(Ray ray);
}
