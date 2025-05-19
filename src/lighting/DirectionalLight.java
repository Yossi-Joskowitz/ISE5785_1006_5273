package lighting;

import primitives.*;

/**
 * This class represents a directional light source in a 3D scene.
 */
public class DirectionalLight extends Light implements LightSource {

    /**
     * The direction of the light source.
     */
    final private Vector direction;

    /**
     * Constructor that creates a light source with a specified intensity.
     *
     * @param direction The direction of the light source.
     * @param intensity The intensity of the light source.
     */
    public DirectionalLight(Color intensity, Vector direction) {
        super(intensity);
        this.direction = direction.normalize();
    }

    @Override
    public Color getIntensity(Point p) {
        return intensity;
    }

    @Override
    public Vector getL(Point p) {
        return direction;
    }

    @Override
    public double getDistance(Point point) {
        return Double.POSITIVE_INFINITY;
    }

}
