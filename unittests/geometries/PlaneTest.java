package geometries;

import primitives.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link Plane} class.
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
        assertDoesNotThrow(() -> new Plane(p1, p2, Point.ZERO), "the Ctor plane with 3 points doesn't work (TC01)");

        Plane p123 = new Plane(p1, p2, Point.ZERO);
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

        // TC01 Normal in any point at the plane
        Vector n = p123.getNormal(p1);

        // Check if the normal vector has a unit length (should be 1)
        assertEquals(1, n.length(), DELTA, "The nurmal is not whit the correct length");

        // Check if the normal vector is perpendicular to the plane's direction vectors
        assertEquals(0, n.dotProduct(p2.subtract(p1)), DELTA, "The nurmal is not whit the correct direction");
        assertEquals(0, n.dotProduct(Point.ZERO.subtract(p1)), DELTA, "The nurmal is not whit the correct direction");


    }
}