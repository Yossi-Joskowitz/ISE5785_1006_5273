package geometries;

import primitives.Point;
import primitives.Ray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * This class represents a collection of geometries.
 */
public class Geometries implements Intersectable {

    /**
     * List of geometries in the collection.
     */
    private final List<Intersectable> geometries = new LinkedList<>();

    /**
     * Constructor that initializes the list of geometries.
     */
    public Geometries() {

    }

    /**
     * Constructor that initializes the list of geometries with a given list.
     *
     * @param geometries The list of geometries to be added.
     */
    public Geometries(Intersectable... geometries) {
        this.add(geometries);
    }

    /**
     * Adds a new geometry to the list.
     *
     * @param geometries The geometry to be added.
     */
    public void add(Intersectable... geometries) {
        this.geometries.addAll(Arrays.asList(geometries));
    }

    @Override
    public List<Point> findIntersections(Ray ray) {
        List<Point> intersections = null;

        for (Intersectable geometry : geometries) {
            List<Point> tempIntersections = geometry.findIntersections(ray);
            if (tempIntersections != null) {
                if (intersections == null) {
                    intersections = new LinkedList<>();
                }
                intersections.addAll(tempIntersections);
            }
        }

        return intersections;
    }
}
