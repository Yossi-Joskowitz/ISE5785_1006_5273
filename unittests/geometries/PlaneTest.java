package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Plane} class.
 */
class PlaneTest {
    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    PlaneTest() {
    }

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
        assertEquals(1, n.length(), DELTA, "The normal is not whit the correct length");

        // TC03: Check if the normal vector is perpendicular to the plane's direction vectors
        assertEquals(0, n.dotProduct(p2.subtract(p1)), DELTA, "The normal is not whit the correct direction");
        assertEquals(0, n.dotProduct(Point.ZERO.subtract(p1)), DELTA, "The normal is not whit the correct direction");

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
        assertEquals(1, n.length(), DELTA, "The normal is not whit the correct length");

        // Check if the normal vector is perpendicular to the plane's direction vectors
        assertEquals(0, n.dotProduct(p2.subtract(p1)), DELTA, "The normal is not whit the correct direction");
        assertEquals(0, n.dotProduct(Point.ZERO.subtract(p1)), DELTA, "The normal is not whit the correct direction");
    }

    /**
     * Test method for {@link Plane#findIntersections(Ray)}.
     */
    @Test
    void testFindIntersections() {
        final Plane plane = new Plane(Point.ZERO, new Vector(0, 0, 1));
        final Vector v001 = new Vector(0, 0, 1);
        final Vector v100 = new Vector(1, 0, 0);
        final Point p100 = new Point(1, 0, 0);
        final Point p001 = new Point(0, 0, 1);
        // ============ Equivalence Partitions Tests ==============

        // TC01: Ray intersects the plane
        final var result1 = plane.findIntersections(new Ray(p001, new Vector(0, 1, -1)));
        assertNotNull(result1, "Ray intersects the plane");
        assertEquals(1, result1.size(), "Wrong number of points");
        assertEquals(List.of(new Point(0, 1, 0)), result1, "Ray intersects the plane");

        // TC02: Ray does not intersect the plane
        assertNull(plane.findIntersections(new Ray(p100, new Vector(0, 1, 2))), "Ray does not intersect the plane");

        // =============== Boundary Values Tests ==================

        // Group 1: Ray is parallel to the plane

        // TC11: Ray is outside the plane
        assertNull(plane.findIntersections(new Ray(new Point(0, 0, 2), v100)), "Ray parallel and outside plane");

        // TC12: Ray is in the plane
        assertNull(plane.findIntersections(new Ray(p100, v100)), "Ray in the plane");

        // Group 2: Ray is orthogonal to the plane

        // TC21: Ray starts before the plane
        final var result2 = plane.findIntersections(new Ray(new Point(0, 0, -1), v001));
        assertNotNull(result2, "Ray orthogonal to plane");
        assertEquals(1, result2.size(), "Wrong number of points");
        assertEquals(List.of(Point.ZERO), result2, "Ray orthogonal to plane");

        // TC22: Ray starts in the plane
        assertNull(plane.findIntersections(new Ray(Point.ZERO, v001)), "Orthogonal ray starts in plane");

        // TC23: Ray starts after the plane
        assertNull(plane.findIntersections(new Ray(p001, v001)), "Orthogonal ray starts after plane");

        // Group 3: Ray is neither parallel non-orthogonal but starts in the plane
        assertNull(plane.findIntersections(new Ray(p100, v001)), "Ray starts in plane and goes out");

        // Group 4: Ray starts at the plane's reference point
        assertNull(plane.findIntersections(new Ray(Point.ZERO, new Vector(0, 1, 1))), "Ray starts at plane's reference point");
    }

}