package geometries;

import primitives.Ray;

import java.util.*;

/**
 * This class represents a collection of geometries.
 */
public class Geometries extends Intersectable {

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

    /**
     * returns a list of all geometries in the collection.
     *
     * @return List of all geometries in the collection.
     */
    public List<Intersectable> getGeometries() {
        List<Intersectable> geomtriesList = new LinkedList<>();
        for (Intersectable geometry : geometries) {
            if (geometry instanceof Geometries) {
                geomtriesList.addAll(((Geometries) geometry).getGeometries());
            } else {
                geomtriesList.add(geometry);
            }
        }
        return geomtriesList;
    }

    @Override
    protected List<Intersection> calculateIntersectionsHelper(Ray ray) {
        List<Intersection> intersections = null;

        for (Intersectable geometry : geometries) {
            List<Intersection> tempIntersections = geometry.calculateIntersections(ray);
            if (tempIntersections != null) {
                if (intersections == null)
                    intersections = new LinkedList<>(tempIntersections);
                else
                    intersections.addAll(tempIntersections);
            }
        }

        return intersections;
    }

    @Override
    protected AABB setBoundingBox() {
        if (geometries.isEmpty()) {
            return null;
        }

        this.boundingBox = geometries.getFirst().getBoundingBox();
        for (Intersectable geometry : geometries) {
            this.boundingBox = this.boundingBox == null ? geometry.getBoundingBox() :
                    this.boundingBox.merge(geometry.getBoundingBox());
        }

        return this.boundingBox;
    }
}
