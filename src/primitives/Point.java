package primitives;

/**
 * Represents a point in a three-dimensional space.
 */
public class Point {

    /**
     * The coordinates of the point.
     */
    protected final Double3 coordinates;

    /**
     * The zero point (origin of the coordinate system).
     */
    public static final Point ZERO = new Point(0, 0, 0);

    /**
     * Constructor to initialize a point with three given coordinates.
     *
     * @param d1 First coordinate
     * @param d2 Second coordinate
     * @param d3 Third coordinate
     */
    public Point(double d1, double d2, double d3) {
        this.coordinates = new Double3(d1, d2, d3);
    }

    /**
     * Constructor to initialize a point with an existing {@link Double3} object.
     *
     * @param coordinates The coordinates as a {@link Double3} object
     */
    public Point(Double3 coordinates) {
        this.coordinates = coordinates;
    }

    /**
     * Adds a vector to this point, returning a new point.
     *
     * @param vector The vector to add
     * @return A new point resulting from the addition
     */
    public Point add(Vector vector) {
        return new Point(this.coordinates.add(vector.coordinates));
    }

    /**
     * Computes the vector from another point to this point.
     *
     * @param other The point from which to subtract
     * @return A vector pointing from the given point to this point
     */
    public Vector subtract(Point other) {
        return new Vector(this.coordinates.subtract(other.coordinates));
    }

    /**
     * Computes the squared distance between this point and another point.
     *
     * @param other The other point
     * @return The squared distance
     */
    public double distanceSquared(Point other) {
        double dx = this.coordinates.d1() - other.coordinates.d1();
        double dy = this.coordinates.d2() - other.coordinates.d2();
        double dz = this.coordinates.d3() - other.coordinates.d3();
        return dx * dx + dy * dy + dz * dz;
    }

    /**
     * Computes the Euclidean distance between this point and another point.
     *
     * @param other The other point
     * @return The Euclidean distance
     */
    public double distance(Point other) {
        return Math.sqrt(distanceSquared(other));
    }


    @Override
    public String toString() {
        return "Point" + coordinates;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        return (obj instanceof Point other)
                && this.coordinates.equals(other.coordinates);
    }

    /**
     * returns the x coordinate of the point.
     *
     * @return the x coordinate
     */
    public int getX() {
        return (int) coordinates.d1();
    }

    /**
     * returns the y coordinate of the point.
     *
     * @return the y coordinate
     */
    public int getY() {
        return (int) coordinates.d2();
    }

    /**
     * returns the z coordinate of the point.
     *
     * @return the z coordinate
     */
    public int getZ() {
        return (int) coordinates.d3();
    }

}
