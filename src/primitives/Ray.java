package primitives;

/**
 * This class represents a ray, which is a half-line in geometry, defined by a starting point and a direction vector.
 * The vector defining the ray is normalized upon initialization.
 */
public class Ray {

    /**
     * The starting point of the ray
     */
    private final Point p;

    /**
     * The direction vector of the ray
     */
    private final Vector direction;

    /**
     * Constructor to initialize a ray with a given point and direction vector.
     *
     * @param p         The starting point of the ray.
     * @param direction The direction vector of the ray.
     * @throws IllegalArgumentException if the direction vector is a zero vector.
     */
    public Ray(Point p, Vector direction) {
        if (direction.coordinates.equals(Double3.ZERO)) {
            throw new IllegalArgumentException("Direction vector cannot be the zero vector.");
        }
        this.p = p;
        this.direction = direction.normalize();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        return (obj instanceof Ray other) &&
                this.p.equals(other.p) &&
                this.direction.equals(other.direction);
    }

    @Override
    public String toString() {
        return "Ray(" + p + ", " + direction + ")";
    }

}
