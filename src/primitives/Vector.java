package primitives;

import static primitives.Util.isZero;

/**
 * This class represents a Vector in 3D space.
 * A Vector is essentially a Point in space, but with a direction and magnitude.
 */
public class Vector extends Point {

    /**
     * A constant representing the (1, 0, 0) vector.
     */
    public static final Vector AXIS_X = new Vector(1, 0, 0);
    /**
     * A constant representing the (0, 1, 0) vector.
     */
    public static final Vector AXIS_Y = new Vector(0, 1, 0);
    /**
     * A constant representing the (0, 0, 1) vector.
     */
    public static final Vector AXIS_Z = new Vector(0, 0, 1);

    /**
     * Constructor that initializes a Vector with three values.
     *
     * @param d1 The x coordinate.
     * @param d2 The y coordinate.
     * @param d3 The z coordinate.
     * @throws IllegalArgumentException if the vector is a zero vector (0,0,0).
     */
    public Vector(double d1, double d2, double d3) {
        super(d1, d2, d3);
        if (this.coordinates.equals(Double3.ZERO)) {
            throw new IllegalArgumentException("Zero vector is not allowed");
        }
    }

    /**
     * Constructor that initializes a Vector from a Double3 object.
     *
     * @param coordinates The 3D coordinates of the vector.
     * @throws IllegalArgumentException if the vector is a zero vector (0,0,0).
     */
    public Vector(Double3 coordinates) {
        super(coordinates);
        if (coordinates.equals(Double3.ZERO)) {
            throw new IllegalArgumentException("Zero vector is not allowed");
        }
    }

    /**
     * Adds this vector to another vector and returns the resulting vector.
     *
     * @param other The vector to add.
     * @return A new Vector representing the sum of the two vectors.
     */
    public Vector add(Vector other) {
        return new Vector(this.coordinates.add(other.coordinates));
    }

    /**
     * Scales this vector by a scalar and returns the resulting vector.
     *
     * @param scalar The scalar to multiply the vector by.
     * @return A new Vector representing the scaled vector.
     */
    public Vector scale(double scalar) {
        return new Vector(this.coordinates.scale(scalar));
    }

    /**
     * Calculates the dot product of this vector and another vector.
     * The dot product is calculated as: (this.x * other.x) + (this.y * other.y) + (this.z * other.z).
     *
     * @param other The other vector to calculate the dot product with.
     * @return The scalar result of the dot product.
     */
    public double dotProduct(Vector other) {
        return this.coordinates.d1() * other.coordinates.d1()
                + this.coordinates.d2() * other.coordinates.d2()
                + this.coordinates.d3() * other.coordinates.d3();
    }

    /**
     * Calculates the cross product of this vector and another vector.
     * The cross product is a new vector that is perpendicular to both original vectors.
     *
     * @param other The other vector to calculate the cross product with.
     * @return A new Vector representing the cross product.
     */
    public Vector crossProduct(Vector other) {
        return new Vector(this.coordinates.d2() * other.coordinates.d3() - this.coordinates.d3() * other.coordinates.d2(),
                this.coordinates.d3() * other.coordinates.d1() - this.coordinates.d1() * other.coordinates.d3(),
                this.coordinates.d1() * other.coordinates.d2() - this.coordinates.d2() * other.coordinates.d1());
    }

    /**
     * Calculates the squared length (magnitude) of the vector.
     *
     * @return The squared length of the vector.
     */
    public double lengthSquared() {
        return this.dotProduct(this);
    }

    /**
     * Calculates the length (magnitude) of the vector.
     *
     * @return The length (magnitude) of the vector.
     */
    public double length() {
        return Math.sqrt(lengthSquared());
    }

    /**
     * Normalizes the vector, making it a unit vector in the same direction.
     *
     * @return A new Vector that is the normalized version of this vector.
     */
    public Vector normalize() {
        return new Vector(this.coordinates.reduce(length()));
    }

    /**
     * Returns a new vector that is the opposite of this vector.
     *
     * @return A new Vector that is the negation of this vector.
     */
    public Vector getOrthogonal() {
        return isZero(coordinates.d1())
                ? new Vector(0, -coordinates.d3(), coordinates.d2()).normalize()
                : new Vector(coordinates.d2(), -coordinates.d1(), 0).normalize();
    }

    @Override
    public String toString() {
        return "Vector" + coordinates;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        return (obj instanceof Vector other)
                && this.coordinates.equals(other.coordinates);
    }
}
