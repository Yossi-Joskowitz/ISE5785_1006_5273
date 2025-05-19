package primitives;

/**
 * Material class represents the material properties of a geometric object.
 */
public class Material {

    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    public Material() {
    }

    /**
     * The ambient coefficient of the material.
     */
    public Double3 kA = Double3.ONE;

    /**
     * The diffuse coefficient of the material.
     */
    public Double3 kD = Double3.ZERO;

    /**
     * The specular coefficient of the material.
     */
    public Double3 kS = Double3.ZERO;

    /**
     * The shininess of the material.
     */
    public int nSh = 0;

    /**
     * The transparency coefficient of the material.
     */
    public Double3 kT = Double3.ZERO;

    /**
     * The reflection coefficient of the material.
     */
    public Double3 kR = Double3.ZERO;

    /**
     * Sets the ambient coefficient of the material with a Double3 value.
     *
     * @param kA the ambient coefficient
     * @return the current Material instance
     */
    public Material setKA(Double3 kA) {
        this.kA = kA;
        return this;
    }

    /**
     * Sets the ambient coefficient of the material with a double value.
     *
     * @param kA the ambient coefficient
     * @return the current Material instance
     */
    public Material setKA(double kA) {
        this.kA = new Double3(kA);
        return this;
    }

    /**
     * Sets the diffuse coefficient of the material with a Double3 value.
     *
     * @param kD the diffuse coefficient
     * @return the current Material instance
     */
    public Material setKD(Double3 kD) {
        this.kD = kD;
        return this;
    }

    /**
     * Sets the diffuse coefficient of the material with a double value.
     *
     * @param kD the diffuse coefficient
     * @return the current Material instance
     */
    public Material setKD(double kD) {
        this.kD = new Double3(kD);
        return this;
    }

    /**
     * Sets the specular coefficient of the material with a Double3 value.
     *
     * @param kS the specular coefficient
     * @return the current Material instance
     */
    public Material setKS(Double3 kS) {
        this.kS = kS;
        return this;

    }

    /**
     * Sets the specular coefficient of the material with a double value.
     *
     * @param kS the specular coefficient
     * @return the current Material instance
     */
    public Material setKS(double kS) {
        this.kS = new Double3(kS);
        return this;
    }

    /**
     * Sets the shininess of the material.
     *
     * @param nSh the shininess value
     * @return the current Material instance
     */
    public Material setShininess(int nSh) {
        this.nSh = nSh;
        return this;
    }

    /**
     * Sets the transparency coefficient of the material with a Double3 value.
     *
     * @param kT the transparency coefficient
     * @return the current Material instance
     */
    public Material setKT(Double3 kT) {
        this.kT = kT;
        return this;
    }

    /**
     * Sets the transparency coefficient of the material with a double value.
     *
     * @param kT the transparency coefficient
     * @return the current Material instance
     */
    public Material setKT(double kT) {
        this.kT = new Double3(kT);
        return this;
    }

    /**
     * Sets the reflection coefficient of the material with a Double3 value.
     *
     * @param kR the reflection coefficient
     * @return the current Material instance
     */
    public Material setKR(Double3 kR) {
        this.kR = kR;
        return this;
    }

    /**
     * Sets the reflection coefficient of the material with a double value.
     *
     * @param kR the reflection coefficient
     * @return the current Material instance
     */
    public Material setKR(double kR) {
        this.kR = new Double3(kR);
        return this;
    }

}
