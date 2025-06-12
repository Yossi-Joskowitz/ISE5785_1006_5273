package renderer;

import geometries.Geometries;
import geometries.Intersectable;
import geometries.Intersectable.Intersection;
import primitives.Color;
import primitives.Ray;
import scene.Scene;

import java.util.LinkedList;
import java.util.List;

/**
 * GridRayTracer uses a regular 3D grid acceleration structure and 3D DDA algorithm to trace rays efficiently.
 */
public class GridRayTracer extends SimpleRayTracer {
    /**
     * The voxel grid used for efficient intersection testing.
     */
    private final RegularGrid grid;

    /**
     * List of infinite geometries in the scene.
     */
    private final List<Intersectable> infiniteGeometries;

    public GridRayTracer(Scene scene) {
        super(scene);
        this.grid = new RegularGrid(scene.geometries);
        this.infiniteGeometries = new LinkedList<>();
        for (Intersectable geo : scene.geometries.getGeometries())
            if (geo.isInfinite())
                this.infiniteGeometries.add(geo);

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
        intersectable.addAll(infiniteGeometries);
        
        Geometries geometries = new Geometries(intersectable.toArray(new Intersectable[0]));
        List<Intersection> intersections = geometries.calculateIntersections(ray);
        return intersections == null ? null : ray.findClosestIntersection(intersections);
    }
}
