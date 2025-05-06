package lighting;

import primitives.Color;

/**
 * The AmbientLight class represents the ambient light in a scene.
 */
public class AmbientLight {
    /**
     * The intensity of the ambient light.
     */
    final private Color intensity;

    /**
     * A constant representing no ambient light.
     */
    final public static AmbientLight NONE = new AmbientLight(Color.BLACK);

    /**
     * Constructor that creates an AmbientLight object with a specified intensity.
     *
     * @param ia The intensity of the ambient light.
     */
    public AmbientLight(Color ia) {
        this.intensity = ia;
    }

    /**
     * Returns the intensity of the ambient light.
     *
     * @return The intensity of the ambient light.
     */
    public Color getIntensity() {
        return intensity;
    }
}
