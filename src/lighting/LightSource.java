package lighting;

import primitives.*;

/**
 * This interface represents a light source in a 3D scene.
 */
public interface LightSource {
    /**
     * Returns the intensity of the light source at a given point.
     *
     * @param p The point at which to calculate the intensity.
     * @return The intensity of the light source at the given point.
     */
    Color getIntensity(Point p);

    /**
     * Returns the direction vector from the light source to a given point.
     *
     * @param p The point at which to calculate the direction vector.
     * @return The direction vector from the light source to the given point.
     */
    Vector getL(Point p);

    /**
     * Returns the distance from the light source to a given point.
     *
     * @param point The point at which to calculate the distance.
     * @return The distance from the light source to the given point.
     */
    double getDistance(Point point);

}
