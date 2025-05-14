package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Cylinder} class.
 */
class CylinderTest {

    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    CylinderTest() {
    }

    /**
     * Test point for the test cases
     */
    private static final Point p1 = new Point(0, 0, 0);
    /**
     * Test vector for the test cases
     */
    private static final Vector v1 = new Vector(0, 0, 1);

    /**
     * Test method for {@link Cylinder#Cylinder(double, double, Ray)}.
     */
    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Valid cylinder creation
        assertDoesNotThrow(() -> new Cylinder(3, 1, new Ray(p1, v1)), "Failed constructing a valid cylinder");

        // =============== Boundary Values Tests ==================
        // TC02: Height is zero
        assertThrows(IllegalArgumentException.class, () -> new Cylinder(0, 1, new Ray(p1, v1)), "Height of cylinder must be greater than zero");

        // TC03: Height is negative
        assertThrows(IllegalArgumentException.class, () -> new Cylinder(-1, 1, new Ray(p1, v1)), "Height of cylinder must be greater than zero");

        // TC04: Radius is zero
        assertThrows(IllegalArgumentException.class, () -> new Cylinder(3, 0, new Ray(p1, v1)), "Radius of cylinder must be greater than zero");

        // TC05: Radius is negative
        assertThrows(IllegalArgumentException.class, () -> new Cylinder(3, -1, new Ray(p1, v1)), "Radius of cylinder must be greater than zero");
    }

    /**
     * Test method for {@link Cylinder#getNormal(Point)}.
     * This test covers all equivalence partitions and boundary values for the method.
     */
    @Test
    void testGetNormal() {
        // Create a cylinder with base at (0,0,0), axis along Z, height 3, radius 1
        Cylinder cylinder = new Cylinder(3, 1, new Ray(new Point(0, 0, 0), new Vector(0, 0, 1)));

        // ============ Equivalence Partitions Tests ==============

        // TC01: Point on the curved surface
        assertEquals(new Vector(1, 0, 0), cylinder.getNormal(new Point(1, 0, 1)), "ERROR: Incorrect normal on the curved surface");

        // TC02: Point on the bottom base
        assertEquals(new Vector(0, 0, -1), cylinder.getNormal(new Point(0.5, 0.5, 0)), "ERROR: Incorrect normal on the bottom base");

        // TC03: Point on the top base
        assertEquals(new Vector(0, 0, 1), cylinder.getNormal(new Point(-0.5, -0.5, 3)), "ERROR: Incorrect normal on the top base");

        // =============== Boundary Values Tests ==================

        // TC04: Center of the bottom base
        assertEquals(new Vector(0, 0, -1), cylinder.getNormal(new Point(0, 0, 0)), "ERROR: Incorrect normal at bottom center");

        // TC05: Center of the top base
        assertEquals(new Vector(0, 0, 1), cylinder.getNormal(new Point(0, 0, 3)), "ERROR: Incorrect normal at top center");

        // TC06: Edge between curved surface and bottom base
        assertEquals(new Vector(0, 0, -1), cylinder.getNormal(new Point(1, 0, 0)), "ERROR: Incorrect normal at bottom edge");

        // TC07: Edge between curved surface and top base
        assertEquals(new Vector(0, 0, 1), cylinder.getNormal(new Point(1, 0, 3)), "ERROR: Incorrect normal at top edge");
    }


    /**
     * Test method for {@link Cylinder#findIntersections(Ray)}.
     */
    @Test
    void testFindIntersections() {
        Cylinder cylinder = new Cylinder(2, 2, new Ray(new Point(0, 0, 0), new Vector(0, 0, 1)));

        // ============ Equivalence Partitions Tests ==============
        // TC01: Ray's line is outside the cylinder (0 points)
        assertNull(cylinder.findIntersections(new Ray(new Point(0, 0, 2), new Vector(0, 0, 1))),
                "Ray's line out of cylinder");

        // TC02: Ray starts before and crosses the cylinder (2 points)
        List<Point> result = cylinder.findIntersections(new Ray(new Point(0, 0, -1), new Vector(0, 0, 1)));
        assertEquals(2, result.size(), "Wrong number of points");

        // TC03: Ray starts inside the cylinder (1 point)
        result = cylinder.findIntersections(new Ray(new Point(0, 0, 1), new Vector(0, 0, 1)));
        assertEquals(1, result.size(), "Wrong number of points");

        // TC04: Ray starts after the cylinder (0 points)
        assertNull(cylinder.findIntersections(new Ray(new Point(0, 0, 3), new Vector(0, 0, 1))),
                "Ray's line out of cylinder");

        // TC05: Ray starts at the cylinder and goes outside (0 points)
        assertNull(cylinder.findIntersections(new Ray(new Point(0, 0, 0), new Vector(0, 0, -1))),
                "Ray's line out of cylinder");

        // TC06: Ray starts at the cylinder and goes inside (1 point)
        result = cylinder.findIntersections(new Ray(new Point(0, 0, 0), new Vector(0, 0, 1)));
        assertEquals(1, result.size(), "Wrong number of points");

        // TC07: Ray intersects the cylinder's top surface (1 point)
        result = cylinder.findIntersections(new Ray(new Point(0, 0, 3), new Vector(0, 0, -1)));
        assertEquals(2, result.size(), "Wrong number of points");

        // TC10: Ray starts at the cylinder's top surface and goes inside (1 point)
        result = cylinder.findIntersections(new Ray(new Point(0, 0, 2), new Vector(0, 0, 1)));
        assertNull(result, "Wrong number of points");

        // TC11: Ray intersects the tube but not the cylinder (0 points)
        assertNull(cylinder.findIntersections(new Ray(new Point(0, 0, 3), new Vector(0, 1, 0))),
                "Ray's line out of cylinder");

        // TC12: Ray tangent to the cylinder's top surface (0 points)
        assertNull(cylinder.findIntersections(new Ray(new Point(0, 0, 2), new Vector(0, 1, 0))),
                "Ray's line out of cylinder");

        // TC13: Ray tangent to the cylinder's bottom surface (0 points)
        assertNull(cylinder.findIntersections(new Ray(new Point(0, 0, 0), new Vector(0, 1, 0))),
                "Ray's line out of cylinder");

        // TC14: Ray tangent to the cylinder's side surface (0 points)
        assertNull(cylinder.findIntersections(new Ray(new Point(0, 2, -1), new Vector(0, 0, 1))),
                "Ray's line out of cylinder");
    }

}