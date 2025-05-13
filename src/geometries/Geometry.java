package geometries;

import primitives.Color;
import primitives.Material;
import primitives.Point;
import primitives.Vector;

/**
 * This abstract class represents a geometric shape.
 */
public abstract class Geometry extends Intersectable {
    /**
     * The color of the geometry.
     */
    protected Color emission = Color.BLACK;

    /**
     * The material of the geometry.
     */
    private Material material = new Material();

    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    public Geometry() {
    }

    /**
     * Gets the color of the geometry.
     *
     * @return The color of the geometry.
     */
    public Color getEmission() {
        return emission;
    }

    /**
     * Sets the color of the geometry.
     *
     * @param emission The color to set.
     * @return The current geometry instance.
     */
    public Geometry setEmission(Color emission) {
        this.emission = emission;
        return this;
    }

    /**
     * Gets the material of the geometry.
     *
     * @return The material of the geometry.
     */
    public Material getMaterial() {
        return material;
    }

    /**
     * Sets the material of the geometry.
     *
     * @param material The material to set.
     * @return The current geometry instance.
     */
    public Geometry setMaterial(Material material) {
        this.material = material;
        return this;
    }
    
    /**
     * Returns the normal vector of the geometry at a given point.
     *
     * @param point A point on the geometry.
     * @return The normal vector at the given point.
     */
    public abstract Vector getNormal(Point point);
}
