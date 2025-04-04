package geometries;

import org.junit.jupiter.api.Test;
import primitives.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Cylinder} class.
 */
class CylinderTest {
    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in
     * assertEquals
     */
    private static final double DELTA = 0.000001;
    /**
     * Test point for the test cases
     */
    private static final Point p1 = new Point(0, 0, 0);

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
        assertThrows(IllegalArgumentException.class, () -> new Cylinder(3, -1, new Ray(p1,v1)), "Radius of cylinder must be greater than zero");
    }

    /**
     * Test method for {@link Cylinder#getNormal(Point)}.
     */
    @Test
    void testGetNormal() {
        // Create a cylinder
        Cylinder cylinder = new Cylinder(3, 1,new Ray(p1,v1));

        // ============ Equivalence Partitions Tests ==============
        // TC01: Normal on the curved surface
        Point p2 = new Point(1, 0, 1);
        Vector v2 = new Vector(1, 0, 0);
        assertEquals(v2, cylinder.getNormal(p2), "ERROR: Incorrect normal on the curved surface");

        // TC02: Normal on the bottom base
        Point p3 = new Point(0.5, 0.5, 0);
        Vector v3 = new Vector(0, 0, -1);
        assertEquals(v3, cylinder.getNormal(p3), "ERROR: Incorrect normal on the bottom base");

        // TC03: Normal on the top base
        Point p4 = new Point(-0.5, -0.5, 3);
        Vector v4 = new Vector(0, 0, 1);
        assertEquals(v4, cylinder.getNormal(p4), "ERROR: Incorrect normal on the top base");

        // =============== Boundary Values Tests ==================
        // TC04: Point on the edge between the curved surface and bottom base
        Point p5 = new Point(1, 0, 0);
        Vector v5 = new Vector(1, 0, 0); // Curved surface normal should dominate
        assertEquals(v5, cylinder.getNormal(p5), "ERROR: Incorrect normal at bottom edge");

        // TC05: Point on the edge between the curved surface and top base
        Point p6 = new Point(1, 0, 3);
        Vector v6 = new Vector(1, 0, 0); // Curved surface normal should dominate
        assertEquals(v6, cylinder.getNormal(p6), "ERROR: Incorrect normal at top edge");
    }



}