package lighting;

import primitives.Color;

/**
 * The AmbientLight class represents the ambient light in a scene.
 */
public class AmbientLight extends Light {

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
        super(ia);
    }

    
}
