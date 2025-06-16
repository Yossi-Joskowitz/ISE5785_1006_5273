package renderer;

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

    /**
     * Constructs a GridRayTracer with the specified scene.
     *
     * @param scene The scene containing the geometries to be traced.
     */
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

    @Override
    protected List<Intersection> findIntersections(Ray ray) {
        List<Intersectable> intersectable = grid.traverse(ray);
        intersectable.addAll(infiniteGeometries);

        List<Intersection> intersections = new LinkedList<>();
        for (Intersectable inter : intersectable) {
            List<Intersection> tempIntersections = inter.calculateIntersections(ray);
            if (tempIntersections != null)
                intersections.addAll(tempIntersections);
        }

        return intersections;
    }
}
