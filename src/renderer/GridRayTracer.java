package renderer;

import geometries.Geometries;
import geometries.Intersectable;
import geometries.Intersectable.Intersection;
import primitives.Color;
import primitives.Ray;
import scene.Scene;

import java.util.List;

/**
 * GridRayTracer uses a regular 3D grid acceleration structure and 3D DDA algorithm to trace rays efficiently.
 */
public class GridRayTracer extends SimpleRayTracer {

    private final RegularGrid grid;

    public GridRayTracer(Scene scene) {
        super(scene);
        this.grid = new RegularGrid(scene.geometries);
    }

    @Override
    public Color traceRay(Ray ray) {
        return super.traceRay(ray);
    }

    /**
     * Traces a ray through the grid and returns the closest intersection.
     *
     * @param ray The ray to trace.
     * @return The closest intersection or null if no intersection is found.
     */
    @Override
    protected Intersection findClosestIntersection(Ray ray) {
        List<Intersectable> intersectable = grid.traverse(ray);
        if (intersectable.isEmpty()) {
            return null; // No intersection found
        }
        Geometries geometries = new Geometries(intersectable.toArray(new Intersectable[0]));
        List<Intersection> intersections = geometries.calculateIntersections(ray);
        return intersections == null ? null : ray.findClosestIntersection(intersections);
    }

}
