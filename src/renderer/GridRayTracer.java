package renderer;

import geometries.Intersectable;
import geometries.Intersectable.Intersection;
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
     * Constructs a GridRayTracer with the specified scene.
     *
     * @param scene The scene containing the geometries to be traced.
     */
    public GridRayTracer(Scene scene) {
        super(scene);
        this.grid = new RegularGrid(scene.geometries);
    }

    @Override
    protected List<Intersection> findIntersections(Ray ray) {
        List<Intersection> intersections = null;
        for (Intersectable inter : grid.traverse(ray)) {
            List<Intersection> tempIntersections = inter.calculateIntersections(ray);
            if (tempIntersections != null)
                if (intersections == null)
                    intersections = new LinkedList<>(tempIntersections);
                else
                    intersections.addAll(tempIntersections);
        }
        return intersections;
    }
}
