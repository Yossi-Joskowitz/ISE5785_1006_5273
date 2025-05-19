package lighting;

import primitives.Color;

/**
 * The Light class represents a light source in a 3D scene.
 */
abstract class Light {
    /**
     * The intensity of the light source.
     */
    protected final Color intensity;

    /**
     * Constructor that creates a light source with a specified intensity.
     *
     * @param intensity The intensity of the light source.
     */
    protected Light(Color intensity) {
        this.intensity = intensity;
    }

    /**
     * Gets the intensity of the light source.
     *
     * @return The intensity of the light source.
     */
    public Color getIntensity() {
        return intensity;
    }

}
