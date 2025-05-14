package lighting;

import primitives.Color;
import primitives.Point;
import primitives.Vector;

/**
 * This class represents a spotlight in a 3D scene.
 */
public class SpotLight extends PointLight {

    /**
     * The direction of the spotlight.
     */
    final private Vector direction;

    /**
     * The narrow beam of the spotlight.
     */
    private int narrowBeam = 1;

    /**
     * Constructor that creates a SpotLight object with a specified position, intensity, and direction.
     *
     * @param intensity The intensity of the spotlight.
     * @param position  The position of the spotlight.
     * @param direction The direction of the spotlight.
     */
    public SpotLight(Color intensity, Point position, Vector direction) {
        super(intensity, position);
        this.direction = direction.normalize();
    }

    /**
     * Sets the constant attenuation coefficient.
     *
     * @param kC The constant attenuation coefficient.
     * @return The current SpotLight object.
     */
    public SpotLight setKc(double kC) {
        super.setKc(kC);
        return this;
    }

    /**
     * Sets the linear attenuation coefficient.
     *
     * @param kL The linear attenuation coefficient.
     * @return The current SpotLight object.
     */
    public SpotLight setKl(double kL) {
        super.setKl(kL);
        return this;
    }

    /**
     * Sets the quadratic attenuation coefficient.
     *
     * @param kQ The quadratic attenuation coefficient.
     * @return The current SpotLight object.
     */
    public SpotLight setKq(double kQ) {
        super.setKq(kQ);
        return this;
    }


    /**
     * Sets the narrow beam of the spotlight.
     *
     * @param narrowBeam The narrow beam of the spotlight.
     * @return The current SpotLight object.
     */
    public SpotLight setNarrowBeam(int narrowBeam) {
        this.narrowBeam = narrowBeam;
        return this;
    }

    @Override
    public Color getIntensity(Point p) {
        return super.getIntensity(p).scale(Math.max(0, Math.pow(direction.dotProduct(getL(p)), narrowBeam)));
    }


}
