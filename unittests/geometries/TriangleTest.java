package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link Triangle}.
 */
class TriangleTest {
    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    TriangleTest() {
    }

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

        Vector n = t1.getNormal(p1);

        assertTrue(n.equals(new Vector(0, 0, 1)) || n.equals(new Vector(0, 0, -1)),
                "The normal is not the correct normal vector");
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
        final Point p100 = new Point(1, 0, 0);
        final Point p001 = new Point(0, 0, 1);
        final Vector v100 = new Vector(1, 0, 0);
        final Vector v001 = new Vector(0, 0, 1);

        // ============ Equivalence Partitions Tests ==============

        // check if the ray is in the plane of the triangle

        // TC01: Ray does not intersect the plane of the triangle
        assertNull(triangle.findIntersections(new Ray(new Point(0, 0, 1), new Vector(0, 1, 2))), "Ray does not intersect the plane of the triangle");

        // check if the ray is in the triangle

        // TC02: Ray intersects inside the triangle
        final var result1 = triangle.findIntersections(new Ray(new Point(0.5, 0.5, 1), v1));
        assertNotNull(result1, "Ray should intersect triangle");
        assertEquals(1, result1.size(), "Wrong number of points");
        assertEquals(List.of(new Point(0.5, 0.5, 0)), result1, "Ray inside triangle should intersect");

        // TC03: Ray intersects outside the triangle - against edge
        assertNull(triangle.findIntersections(new Ray(new Point(1, -1, 1), v1)), "Ray outside triangle near edge should not intersect");

        // TC04: Ray intersects outside the triangle - against vertex
        assertNull(triangle.findIntersections(new Ray(new Point(-1, -1, 1), v1)), "Ray outside triangle vertex edge should not intersect");


        // =============== Boundary Values Tests ==================


        // check if the ray is in the plane of the triangle

        // Group 1: Ray is parallel to the plane of the triangle

        // TC11: Ray is outside the plane of the triangle
        assertNull(triangle.findIntersections(new Ray(new Point(0, 0, 2), v100)), "Ray parallel and outside plane of triangle");

        // TC12: Ray is in the plane of the triangle
        assertNull(triangle.findIntersections(new Ray(p100, v100)), "Ray in the plane of the triangle");

        // Group 2: Ray is orthogonal to the plane

        // TC21: Ray starts before the plane of the triangle
        final var result2 = triangle.findIntersections(new Ray(new Point(0.5, 0.5, -1), v001));
        assertNotNull(result2, "Ray orthogonal to plane should intersect");
        assertEquals(1, result2.size(), "Wrong number of points");
        assertEquals(List.of(new Point(0.5, 0.5, 0)), result2, "Ray orthogonal to plane should intersect at origin");

        // TC22: Ray starts in the plane
        assertNull(triangle.findIntersections(new Ray(new Point(0.5, 0.5, 0), v001)), "Orthogonal ray starts in plane");

        // TC23: Ray starts after the plane
        assertNull(triangle.findIntersections(new Ray(p001, v001)), "Orthogonal ray starts after plane");

        // TC31: Ray is neither parallel non orthogonal but starts in the plane
        assertNull(triangle.findIntersections(new Ray(p100, new Vector(1, 1, 1))), "Ray starts in plane and goes out");


        //Group 4: check if the ray is in the plane of the triangle

        // TC41: Ray intersects exactly on edge of triangle
        assertNull(triangle.findIntersections(new Ray(new Point(0, 0.5, 1), v1)), "Ray on triangle edge should not be considered intersection");


        // TC42: Ray intersects exactly on vertex of triangle
        assertNull(triangle.findIntersections(new Ray(new Point(0, 0, 1), v1)), "Ray on triangle vertex should not be considered intersection");

        // TC43: Ray intersects on edge continuation (outside triangle)
        assertNull(triangle.findIntersections(new Ray(new Point(0, -0.5, 1), v1)), "Ray on edge continuation should not intersect triangle");

    }

}