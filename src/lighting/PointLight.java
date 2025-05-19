package lighting;

import primitives.*;

import static primitives.Util.alignZero;

/**
 * This class represents a point light source in a 3D scene.
 */
public class PointLight extends Light implements LightSource {

    /**
     * The position of the point light source.
     */
    final protected Point position;

    /**
     * The constant attenuation coefficient.
     */
    private Double kC = 1d;

    /**
     * The linear attenuation coefficient.
     */
    private Double kL = 0d;

    /**
     * The quadratic attenuation coefficient.
     */
    private Double kQ = 0d;

    /**
     * Constructor that creates a PointLight object with a specified position and intensity.
     *
     * @param position  The position of the point light source.
     * @param intensity The intensity of the point light source.
     */
    public PointLight(Color intensity, Point position) {
        super(intensity);
        this.position = position;
    }

    /**
     * Sets the constant attenuation coefficient.
     *
     * @param kC The constant attenuation coefficient.
     * @return The current PointLight object.
     */
    public PointLight setKc(double kC) {
        if (alignZero(kC) <= 0)
            throw new IllegalArgumentException("kC must be greater than zero");
        this.kC = kC;
        return this;
    }

    /**
     * Sets the linear attenuation coefficient.
     *
     * @param kL The linear attenuation coefficient.
     * @return The current PointLight object.
     */
    public PointLight setKl(double kL) {
        if (kL < 0)
            throw new IllegalArgumentException("kL must be greater than or equal to zero");
        this.kL = kL;
        return this;
    }

    /**
     * Sets the quadratic attenuation coefficient.
     *
     * @param kQ The quadratic attenuation coefficient.
     * @return The current PointLight object.
     */
    public PointLight setKq(double kQ) {
        if (kQ < 0)
            throw new IllegalArgumentException("kL must be greater than or equal to zero");
        this.kQ = kQ;
        return this;
    }

    @Override
    public Color getIntensity(Point p) {
        double d = position.distance(p);
        double attenuation = kC + kL * d + kQ * d * d;
        return intensity.scale(1d / attenuation);
    }

    @Override
    public Vector getL(Point p) {
        return p.subtract(position).normalize();
    }

    @Override
    public double getDistance(Point point) {
        return position.distance(point);
    }
}
