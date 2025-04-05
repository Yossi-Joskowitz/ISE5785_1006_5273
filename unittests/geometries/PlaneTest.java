package geometries;

import primitives.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test class for {@link Plane}.
 * <p>
 * This class contains unit tests for the methods of the {@link Plane} class.
 * It includes tests for the constructor of the plane with three points, as well as the {@link Plane#getNormal(Point)} method.
 * The tests cover valid inputs, as well as boundary conditions for the constructor and normal vector calculation.
 * </p>
 */
class PlaneTest {

    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in
     * assertEquals
     */
    private static final double DELTA = 0.000001;

    /**
     * Test point for the test cases
     */
    private static final Point p1 = new Point(2, 0, 0);

    /**
     * Test point for the test cases
     */
    private static final Point p2 = new Point(0, 2, 0);


    /**
     * Test method for {@link Plane#Plane(Point, Point, Point)}.
     */
    @Test
    void testConstructorWhitPoints() {
        // ============ Equivalence Partitions Tests ==============

        //TC01: Testing the plane that was made by three point
        Plane p123 = null;
        try {
            p123 = new Plane(p1, p2, Point.ZERO);
        } catch (IllegalArgumentException ex) {
            fail("the Ctor plane with 3 points doesn't work (TC01)");
        }

        Vector n = p123.getNormal(p1);

        // TC02: Check if the normal vector has a unit length (should be 1)
        assertEquals(1, n.length(), DELTA, "The nurmal is not whit the correct length");

        // TC03: Check if the normal vector is perpendicular to the plane's direction vectors
        assertEquals(0, n.dotProduct(p2.subtract(p1)), DELTA, "The nurmal is not whit the correct direction");
        assertEquals(0, n.dotProduct(Point.ZERO.subtract(p1)), DELTA, "The nurmal is not whit the correct direction");

        // =============== Boundary Values Tests ==================

        // TC04: Two points are the same
        assertThrows(IllegalArgumentException.class, () -> new Plane(p2, p1, p1), "Two points are the same");
        assertThrows(IllegalArgumentException.class, () -> new Plane(p1, p1, p2), "Two points are the same");
        assertThrows(IllegalArgumentException.class, () -> new Plane(p1, p2, p1), "Two points are the same");

        // TC05: All points are  the same
        assertThrows(IllegalArgumentException.class, () -> new Plane(p1, p1, p1), "All points are the same");

        // TC06: The points are on the same line
        assertThrows(IllegalArgumentException.class, () -> new Plane(Point.ZERO, p1, new Point(4, 0, 0)), "Plane was created with points on the same line");

    }

    /**
     * Test method for {@link Plane#getNormal(primitives.Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partitions Tests ==============

        // Create a plane using three points
        Plane p123 = new Plane(p1, p2, Point.ZERO);
        // TC01: Testing the getNormal in the Plane
        assertDoesNotThrow(() -> p123.getNormal(p1), "The get normal function does not work.");

        Vector n = p123.getNormal(p1);

        // TC02: Check if the normal vector has a unit length (should be 1)
        assertEquals(1, n.length(), DELTA, "The nurmal is not whit the correct length");

        // TC03: Check if the normal vector is perpendicular to the plane's direction vectors
        assertEquals(0, n.dotProduct(p2.subtract(p1)), DELTA, "The nurmal is not whit the correct direction");
        assertEquals(0, n.dotProduct(Point.ZERO.subtract(p1)), DELTA, "The nurmal is not whit the correct direction");

        // TC04: Check if the normal is in the correct direction (either (0,0,1) or (0,0,-1))
        assertTrue(n.equals(new Vector(0, 0, 1)) || n.equals(new Vector(0, 0, -1)),
                "The normal is not in the correct direction");

    }
}