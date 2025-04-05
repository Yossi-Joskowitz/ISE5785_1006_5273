package geometries;

import org.junit.jupiter.api.Test;
import primitives.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link Tube}.
 * <p>
 * This class contains unit tests for the methods of the {@link Tube} class.
 * It includes tests for the constructor of the tube and the {@link Tube#getNormal(Point)} method.
 * The tests cover valid inputs, as well as boundary conditions for both the constructor and normal vector calculation.
 * </p>
 */
class TubeTest {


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
     * Test method for {@link Tube#Tube(double, Ray)} constructor.
     * This test verifies proper behavior for creating a tube with valid and invalid parameters.
     */
    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============
        Ray r1 = new Ray(p1, new Vector(0, 0, 1));
        // TC01: Testing the constructor of the tube
        assertDoesNotThrow(() -> new Tube(1, r1), "Failed constructing a correct tube");

        // TC02: Testing the tube that was radius is 0 or negative
        assertThrows(IllegalArgumentException.class, () -> new Tube(0, r1), "Failed constructing a correct tube");
        assertThrows(IllegalArgumentException.class, () -> new Tube(-1, r1), "Failed constructing a correct tube");
    }

    /**
     * Test method for {@link geometries.Tube#getNormal(primitives.Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partitions Tests ==============
        Tube tube = new Tube(1, new Ray(new Point(0, 0, 0), new Vector(0, 0, 1)));
        Point p = new Point(0, 1, 0);

        // TC01: Testing the getNormal in the tube
        assertDoesNotThrow(() -> tube.getNormal(p), "ERROR: getNormal of tube doesn't throw if the point is the center");

        // Compute the normal
        Vector normal = tube.getNormal(p);

        // TC02: Check if the normal vector has a unit length (should be 1)
        assertEquals(1, normal.length(), "The normal vector is not unit length");

        //============== Boundary Values Tests ==================
        // TC03: Check if the normal vector is perpendicular to the tube's radius
        assertEquals(new Vector(0, 1, 0), normal, "The normal vector is incorrect");
    }
}