package primitives;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


/**
 * Unit tests for the Point class.
 * <p>
 * This class contains unit tests for the methods of the {@link Point} class.
 * </p>
 */
class PointTest {
    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    PointTest() {
    }

    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in
     * assertEquals
     */
    private static final double DELTA = 0.000001;

    /**
     * Test point for the test cases
     */
    private static final Point p = new Point(1, 2, 3);

    /**
     * Test method for {@link Point#Point(double, double, double)}.
     */
    @Test
    void testAdd() {

        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test
        assertEquals(new Point(5, 7, 9), p.add(new Vector(4, 5, 6)), "ERROR: add() wrong result");

        // =============== Boundary Values Tests ==================
        // TC02 : Adding a negative vector
        assertEquals(Point.ZERO, p.add(new Vector(-1, -2, -3)), "ERROR: add() wrong result");

    }


    /**
     * Test method for {@link Point#subtract(Point)}.
     */
    @Test
    void testSubtract() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test
        assertEquals(new Vector(1, 2, 3), p.subtract(Point.ZERO), "ERROR: subtract() wrong result");
    }


    /**
     * Test method for {@link Point#subtract(Point)}.
     */
    @Test
    void testDistanceSquared() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: distance to another point
        assertEquals(14, p.distanceSquared(Point.ZERO), DELTA, "ERROR: distanceSquared() wrong result");

        // TC02: distance to another point
        assertEquals(14, Point.ZERO.distanceSquared(p), DELTA, "ERROR: distanceSquared() wrong result");

        // =============== Boundary Values Tests ==================
        // TC03: distance to itself
        assertEquals(0, p.distanceSquared(p), DELTA, "ERROR: distanceSquared() wrong result");


    }

    /**
     * Test method for {@link Point#distance(Point)}.
     */
    @Test
    void testDistance() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: distance to another point
        assertEquals(Math.sqrt(14), p.distance(Point.ZERO), DELTA, "ERROR: distance() wrong result");

        // TC02: distance to another point
        assertEquals(Math.sqrt(14), Point.ZERO.distance(p), DELTA, "ERROR: distance() wrong result");

        // =============== Boundary Values Tests ==================
        // TC03: distance to itself
        assertEquals(0, p.distance(p), DELTA, "ERROR: distance() wrong result");
    }
}