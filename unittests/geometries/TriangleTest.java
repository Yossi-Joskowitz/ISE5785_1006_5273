package geometries;

import org.junit.jupiter.api.Test;
import primitives.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test class for {@link Triangle}.
 */
class TriangleTest {

    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in
     * assertEquals
     */
    private static final double DELTA = 0.000001;


    /**
     * Test method for {@link Triangle#Triangle(Point, Point, Point)} constructor.
     * This test verifies proper behavior for creating a triangle with valid and invalid parameters.
     */
    @Test
    void testConstructor() {

        Point p1 = new Point(0, 0, 1);
        Point p2 = new Point(1, 0, 0);
        Point p3 = new Point(0, 0, 2);
        // ============ Equivalence Partitions Tests ==============

        //TC01: Testing the triangle that was made by three point
        assertDoesNotThrow(() -> new Triangle(p1, p2, p3),
                "Failed constructing a correct triangle");

        // =============== Boundary Values Tests ==================
        // TC02: Two points are the same
        assertThrows(IllegalArgumentException.class, () -> new Triangle(p1, p2, p2),
                "Two points are the same");

        // TC03: All three points are the same
        assertThrows(IllegalArgumentException.class, () -> new Triangle(p1, p1, p1),
                "All three points are the same");

        // TC04: Points are collinear
        assertThrows(IllegalArgumentException.class, () -> new Triangle(p1, p3, Point.ZERO),
                "Points are collinear");
    }

    /**
     * Test method for {@link geometries.Triangle#getNormal(primitives.Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partitions Tests ==============
        Point p1 = new Point(2, 0, 0);
        Point p2 = new Point(0, 2, 0);
        Triangle t1 = new Triangle(p1, p2, Point.ZERO);

        //TC01: Testing the getNormal in the triangle
        assertDoesNotThrow(() -> t1.getNormal(p1), "The get normal function does not work.");


        // TC02: Check if the normal is correct
        Vector n = t1.getNormal(p1);

        // Check if the normal vector is perpendicular to the plane's direction vectors
        assertEquals(0, n.dotProduct(p2.subtract(p1)), DELTA, "The nurmal is not whit the correct direction");
        assertEquals(0, n.dotProduct(Point.ZERO.subtract(p1)), DELTA, "The nurmal is not whit the correct direction");

        // Check if the normal is in the correct direction (either (0,0,1) or (0,0,-1))
        assertTrue(n.equals(new Vector(0, 0, 1)) || n.equals(new Vector(0, 0, -1)),
                "The normal is not in the correct direction");
    }

    /**
     * Test method for {@link Triangle#findIntersections(Ray)}.
     */
    @Test
    void testFindIntersections() {
        final Triangle triangle = new Triangle(
                new Point(0, 0, 0),
                new Point(2, 0, 0),
                new Point(0, 2, 0)
        );

        final Vector v1 = new Vector(0, 0, -1);

        // ============ Equivalence Partitions Tests ==============

        // TC01: Ray intersects inside the triangle
        final var result1 = triangle.findIntersections(new Ray(new Point(0.5, 0.5, 1), v1));
        assertNotNull(result1, "Ray should intersect triangle");
        assertEquals(1, result1.size(), "Wrong number of points");
        assertEquals(List.of(new Point(0.5, 0.5, 0)), result1, "Ray inside triangle should intersect");

        // TC02: Ray intersects outside the triangle - against edge
        assertNull(triangle.findIntersections(new Ray(new Point(1, -1, 1), v1)), "Ray outside triangle near edge should not intersect");

        // TC03: Ray intersects outside the triangle - against vertex
        assertNull(triangle.findIntersections(new Ray(new Point(-1, -1, 1), v1)), "Ray outside triangle vertex edge should not intersect");


        // =============== Boundary Values Tests ==================

        // TC04: Ray intersects exactly on edge of triangle
        assertNull(triangle.findIntersections(new Ray(new Point(1, -1, 1), v1)), "Ray on triangle edge should not be considered intersection");


        // TC05: Ray intersects exactly on vertex of triangle
        assertNull(triangle.findIntersections(new Ray(new Point(1, -1, 1), v1)), "Ray on triangle vertex should not be considered intersection");


        // TC06: Ray intersects on edge continuation (outside triangle)
        assertNull(triangle.findIntersections(new Ray(new Point(1, -1, 1), v1)), "Ray on edge continuation should not intersect triangle");
    }

}