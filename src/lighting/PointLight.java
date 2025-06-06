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
     * The size of the light source.
     */
    protected double sizeOfLight = 0;

    /**
     * The number of samples for soft shadows.
     */
    protected int numOfSamples = 1;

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
     * Copy constructor that creates a PointLight object from another PointLight object
     *
     * @param other    The PointLight object to copy.
     * @param position The position of the new PointLight object.
     */
    public PointLight(PointLight other, Point position) {
        super(other.intensity);
        this.position = position;
        this.kC = other.kC;
        this.kL = other.kL;
        this.kQ = other.kQ;
        this.sizeOfLight = other.sizeOfLight;
        this.numOfSamples = other.numOfSamples;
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

    /**
     * Sets the radius of the point light source.
     *
     * @param size The radius of the point light source.
     * @return The current PointLight object.
     */
    public PointLight setSizeOfLight(double size) {
        if (size < 0)
            throw new IllegalArgumentException("Radius must be greater than or equal to zero");
        this.sizeOfLight = size;
        return this;
    }

    /**
     * Sets the number of samples for soft shadows.
     *
     * @param numOfSamples The number of samples for soft shadows.
     * @return The current PointLight object.
     */
    public PointLight setNumOfSamples(int numOfSamples) {
        if (numOfSamples < 1)
            throw new IllegalArgumentException("Number of samples must be greater than or equal to one");
        this.numOfSamples = numOfSamples;
        return this;
    }

    @Override
    public int getNumOfSamples() {
        return numOfSamples;
    }

    @Override
    public double getSizeOfLight() {
        return sizeOfLight;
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
    public Point getPosition() {
        return position;
    }

    @Override
    public double getDistance(Point point) {
        return position.distance(point);
    }
}
