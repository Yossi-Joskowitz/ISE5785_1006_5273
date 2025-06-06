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


    /**
     * returns the number of samples for soft shadows.
     *
     * @return the number of samples for soft shadows
     */
    default int getNumOfSamples() {
        return 1;
    }

    /**
     * Returns the size of the light source.
     *
     * @return The size of the light source.
     */
    default double getSizeOfLight() {
        return 0;
    }


    /**
     * Returns the position of the light source.
     *
     * @return The position of the light source.
     */
    default Point getPosition() {
        return null;
    }
}
