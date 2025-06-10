package renderer;

import primitives.Point;
import primitives.Vector;

import java.util.*;

import static primitives.Util.isZero;

/**
 * This class represents a blackboard in a 3D scene, which can be either circular or square.
 */
public class Blackboard {
    /**
     * The center point of the blackboard.
     */
    private final Point center;

    /**
     * The right and up vectors defining the orientation of the blackboard.
     */
    private final Vector right;

    /**
     * The up vector defining the orientation of the blackboard.
     */
    private final Vector up;

    /**
     * The size of the blackboard, which is half the width/height.
     */
    private final double size;

    /**
     * Indicates whether the blackboard is circular or square.
     */
    private final boolean isCircle;

    /**
     * A random number generator used for generating sample points.
     */
    private static final Random rand = new Random();

    /**
     * Constructor for creating a Blackboard object.
     *
     * @param center    The center point of the blackboard
     * @param direction The direction vector
     * @param size      The size of the blackboard (half the width/height)
     * @param isCircle  If true, the blackboard is circular; if false, it is square
     */
    public Blackboard(Point center, Vector direction, double size, boolean isCircle) {
        this.center = center;
        this.size = size;
        this.isCircle = isCircle;

        Vector arbitrary = isZero(direction.getX()) ? new Vector(1, 0, 0) : new Vector(0, 1, 0);
        this.right = direction.getOrthogonal();
        this.up = direction.crossProduct(right).normalize();
    }

    /**
     * Generates a list of sample points on the blackboard.
     *
     * @param numSamples The number of sample points to generate
     * @return A list of sample points on the blackboard
     */
    public List<Point> generateSamplePoints(int numSamples) {
        List<Point> points = new LinkedList<>();

        final double areaRatio = 1.27324;
        int gridSize = (int) Math.ceil(Math.sqrt(isCircle ? numSamples * areaRatio : numSamples));
        double cellSize = 2 * size / gridSize;

        for (int i = 0; i < gridSize; i++) {
            double baseX = -size + i * cellSize;

            for (int j = 0; j < gridSize; j++) {
                double baseY = -size + j * cellSize;

                double pointX = baseX + rand.nextDouble() * cellSize;
                double pointy = baseY + rand.nextDouble() * cellSize;

                if (!isCircle || (pointX * pointX + pointy * pointy <= size * size)) {
                    Point p = center.add(right.scale(pointX)).add(up.scale(pointy));
                    points.add(p);
                }
            }
        }

        return points;
    }

}
