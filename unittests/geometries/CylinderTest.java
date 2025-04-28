package geometries;

import org.junit.jupiter.api.Test;
import primitives.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Cylinder} class.
 */
class CylinderTest {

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

}