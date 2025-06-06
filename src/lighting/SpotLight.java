package lighting;

import primitives.*;

import static java.lang.Math.pow;
import static primitives.Util.alignZero;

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
     * Copy constructor that creates a SpotLight object from another SpotLight object.
     *
     * @param other    The SpotLight object to copy.
     * @param position The position of the new SpotLight object.
     */
    public SpotLight(SpotLight other, Point position) {
        super(other, position);
        this.direction = other.direction;
        this.narrowBeam = other.narrowBeam;
    }

    /**
     * Sets the constant attenuation coefficient.
     *
     * @param kC The constant attenuation coefficient.
     * @return The current SpotLight object.
     */
    public SpotLight setKc(double kC) {
        return (SpotLight) super.setKc(kC);
    }

    /**
     * Sets the linear attenuation coefficient.
     *
     * @param kL The linear attenuation coefficient.
     * @return The current SpotLight object.
     */
    public SpotLight setKl(double kL) {
        return (SpotLight) super.setKl(kL);
    }

    /**
     * Sets the quadratic attenuation coefficient.
     *
     * @param kQ The quadratic attenuation coefficient.
     * @return The current SpotLight object.
     */
    public SpotLight setKq(double kQ) {
        return (SpotLight) super.setKq(kQ);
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

    /**
     * Gets the direction of the spotlight.
     *
     * @return The direction of the spotlight.
     */
    public Vector getDirection() {
        return direction;
    }

    @Override
    public Color getIntensity(Point p) {
        double cosAngle = direction.dotProduct(getL(p));
        return alignZero(cosAngle) <= 0 ? Color.BLACK : super.getIntensity(p).scale(pow(cosAngle, narrowBeam));
    }

}
