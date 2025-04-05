package primitives;

/**
 * This class represents a ray, which is a half-line in geometry, defined by a starting point and a direction vector.
 * The vector defining the ray is normalized upon initialization.
 */
public class Ray {

    /**
     * The starting point of the ray
     */
    private final Point head;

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
        this.head = p;
        this.direction = direction.normalize();
    }

    /**
     * Constructor to initialize a ray with a given point and direction vector.
     * The direction vector is normalized upon initialization.
     *
     * @return The normalized direction vector of the ray.
     */
    public Point getHead() {
        return head;
    }

    /**
     * Returns the direction vector of the ray.
     *
     * @return The direction vector of the ray.
     */
    public Vector getDirection() {
        return direction;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        return (obj instanceof Ray other) &&
                this.head.equals(other.head) &&
                this.direction.equals(other.direction);
    }

    @Override
    public String toString() {
        return "Ray(" + head + ", " + direction + ")";
    }

}
