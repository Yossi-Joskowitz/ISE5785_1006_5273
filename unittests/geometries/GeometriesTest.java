package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link Geometries}.
 * <p>
 * This class contains unit tests for the methods of the {@link Geometries} class.
 * </p>
 */
class GeometriesTest {

    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    GeometriesTest() {
    }

    /**
     * Test method for {@link Geometries#findIntersections(Ray)}.
     */
    @Test
    void testFindIntersections() {
        Sphere sphere = new Sphere(new Point(0, 0, 5), 1);
        Plane plane = new Plane(new Point(0, 0, 5), new Vector(0, 0, 1));
        Triangle triangle = new Triangle(new Point(-1, 0, 5), new Point(1, 0, 5), new Point(0, 1, 5));

        Geometries geoHit = new Geometries(sphere, plane, triangle);
        // ============ Equivalence Partitions Tests ==============

        //TC01: Some geometries hit
        Ray raySomeHit = new Ray(new Point(0, -1, 0), new Vector(0, 1, 5));
        List<Point> result2 = geoHit.findIntersections(raySomeHit);
        assertNotNull(result2, "Expected intersections");
        assertEquals(3, result2.size(), "Expected intersections with some geometries");

        // =============== Boundary Values Tests ==================

        //TC02: Empty geometries
        Geometries emptyGeometries = new Geometries();
        assertNull(emptyGeometries.findIntersections(new Ray(new Point(0, 0, 1), new Vector(0, 0, 1))), "Empty geometries should return null");

        // TC02: No intersections
        assertNull(geoHit.findIntersections(new Ray(new Point(0, 0, 1), new Vector(0, 0, -1))), "No intersections expected");

        //TC03: One geometry hit
        List<Point> result1 = geoHit.findIntersections(new Ray(new Point(2, 2, 0), new Vector(0, 1, 5)));
        assertNotNull(result1, "Expected one intersection");
        assertEquals(1, result1.size(), "Expected one intersection");

        //TC05: All geometries hit
        List<Point> result3 = geoHit.findIntersections(new Ray(new Point(0, -1, 0), new Vector(0, 1, 4)));
        assertNotNull(result3, "Expected intersections with all geometries");
        assertEquals(4, result3.size(), "Expected intersections with all geometries");
    }
}