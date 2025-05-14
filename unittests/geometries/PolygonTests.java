package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testing Polygons
 *
 * @author Dan
 */
class PolygonTests {
    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    PolygonTests() {
    }

    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in
     * assertEquals
     */
    private static final double DELTA = 0.000001;

    /**
     * Test method for {@link geometries.Polygon#Polygon(primitives.Point...)}.
     */
    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============

        // TC01: Correc t concave quadrangularwith vertices in correct order
        assertDoesNotThrow(() -> new Polygon(new Point(0, 0, 1),
                        new Point(1, 0, 0),
                        new Point(0, 1, 0),
                        new Point(-1, 1, 1)),
                "Failed constructing a correct polygon");

        // TC02: Wrong vertices order
        assertThrows(IllegalArgumentException.class, //
                () -> new Polygon(new Point(0, 0, 1), new Point(0, 1, 0), new Point(1, 0, 0), new Point(-1, 1, 1)), //
                "Constructed a polygon with wrong order of vertices");

        // TC03: Not in the same plane
        assertThrows(IllegalArgumentException.class, //
                () -> new Polygon(new Point(0, 0, 1), new Point(1, 0, 0), new Point(0, 1, 0), new Point(0, 2, 2)), //
                "Constructed a polygon with vertices that are not in the same plane");

        // TC04: Concave quadrangular
        assertThrows(IllegalArgumentException.class, //
                () -> new Polygon(new Point(0, 0, 1), new Point(1, 0, 0), new Point(0, 1, 0),
                        new Point(0.5, 0.25, 0.5)), //
                "Constructed a concave polygon");

        // =============== Boundary Values Tests ==================

        // TC10: Vertex on a side of a quadrangular
        assertThrows(IllegalArgumentException.class, //
                () -> new Polygon(new Point(0, 0, 1), new Point(1, 0, 0), new Point(0, 1, 0),
                        new Point(0, 0.5, 0.5)),
                "Constructed a polygon with vertix on a side");

        // TC11: Last point = first point
        assertThrows(IllegalArgumentException.class, //
                () -> new Polygon(new Point(0, 0, 1), new Point(1, 0, 0), new Point(0, 1, 0), new Point(0, 0, 1)),
                "Constructed a polygon with vertice on a side");

        // TC12: Co-located points
        assertThrows(IllegalArgumentException.class, //
                () -> new Polygon(new Point(0, 0, 1), new Point(1, 0, 0), new Point(0, 1, 0), new Point(0, 1, 0)),
                "Constructed a polygon with vertice on a side");

    }

    /**
     * Test method for {@link geometries.Polygon#getNormal(primitives.Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: There is a simple single test here - using a quad
        Point[] pts =
                {new Point(0, 0, 1), new Point(1, 0, 0), new Point(0, 1, 0), new Point(-1, 1, 1)};
        Polygon pol = new Polygon(pts);
        // ensure there are no exceptions
        assertDoesNotThrow(() -> pol.getNormal(new Point(0, 0, 1)), "");
        // generate the test result
        Vector result = pol.getNormal(new Point(0, 0, 1));
        // ensure |result| = 1
        assertEquals(1, result.length(), DELTA, "Polygon's normal is not a unit vector");
        // ensure the result is orthogonal to all the edges
        for (int i = 0; i < 3; ++i)
            assertEquals(0d, result.dotProduct(pts[i].subtract(pts[i == 0 ? 3 : i - 1])), DELTA,
                    "Polygon's normal is not orthogonal to one of the edges");
    }

    /**
     * Test method for {@link geometries.Polygon#findIntersections(Ray)}.
     */
    @Test
    void testFindIntersections() {
        final Polygon polygon = new Polygon(
                new Point(0, 0, 0),
                new Point(2, 0, 0),
                new Point(2, 2, 0),
                new Point(0, 2, 0)
        );

        final Vector v1 = new Vector(0, 0, -1);
        final Vector v001 = new Vector(0, 0, 1);
        final Vector v100 = new Vector(1, 0, 0);
        final Point p100 = new Point(1, 0, 0);


        // ============ Equivalence Partitions Tests ==============

        // TC01: Ray intersects inside the polygon
        var result = polygon.findIntersections(new Ray(new Point(1, 1, 1), v1));
        assertNotNull(result, "Ray should intersect polygon");
        assertEquals(1, result.size(), "Wrong number of points");
        assertEquals(List.of(new Point(1, 1, 0)), result, "Wrong intersection point inside polygon");

        // TC02: Ray intersects outside polygon - near edge
        assertNull(polygon.findIntersections(new Ray(new Point(3, 1, 1), v1)), "Ray outside near edge should not intersect");

        // TC03: Ray intersects outside polygon - near vertex
        assertNull(polygon.findIntersections(new Ray(new Point(3, 3, 1), v1)), "Ray outside near vertex should not intersect");

        // =============== Boundary Values Tests ==================

        // TC04: Ray intersects exactly on edge of polygon
        assertNull(polygon.findIntersections(new Ray(new Point(1, 0, 1), v1)), "Ray on edge should not be considered intersection");

        // TC05: Ray intersects exactly on vertex of polygon
        assertNull(polygon.findIntersections(new Ray(new Point(2, 0, 1), v1)), "Ray on vertex should not be considered intersection");

        // TC06: Ray intersects on edge continuation (extends beyond polygon)
        assertNull(polygon.findIntersections(new Ray(new Point(2.5, 0, 1), v1)), "Ray on edge continuation should not intersect");


        // =============== Plane Related Tests ==================

        // Group 1: Ray is parallel to the plane of the polygon

        // TC11: Ray parallel and outside the plane
        assertNull(polygon.findIntersections(new Ray(new Point(0, 0, 1), v100)), "Ray parallel and outside the plane should not intersect");

        // TC12: Ray parallel and in the plane
        assertNull(polygon.findIntersections(new Ray(p100, v100)), "Ray parallel and in the plane should not intersect");

        // Group 2: Ray is orthogonal to the plane

        // TC21: Ray orthogonal to the plane, starting before the plane
        var result2 = polygon.findIntersections(new Ray(new Point(1, 1, -1), v001));
        assertNotNull(result2, "Orthogonal ray from below should intersect polygon");
        assertEquals(1, result2.size(), "Wrong number of points");
        assertEquals(List.of(new Point(1, 1, 0)), result2, "Wrong intersection point for orthogonal ray");

        // TC22: Ray orthogonal to the plane, starting in the plane
        assertNull(polygon.findIntersections(new Ray(new Point(1, 1, 0), v001)), "Orthogonal ray starting inside plane should not intersect");

        // TC23: Ray orthogonal to the plane, starting after the plane
        assertNull(polygon.findIntersections(new Ray(new Point(1, 1, 1), v001)), "Orthogonal ray starting after the plane should not intersect");

        // Group 3: Ray is neither parallel nor orthogonal but starts in the plane

        // TC31: Ray starts in the plane and goes upwards (non-orthogonal)
        assertNull(polygon.findIntersections(new Ray(p100, new Vector(1, 1, 1))), "Ray starting in plane going upwards should not intersect");

    }


}
