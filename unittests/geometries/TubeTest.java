package geometries;

import org.junit.jupiter.api.Test;
import primitives.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link Tube}.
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
        assertThrows(IllegalArgumentException.class, () -> new Tube(0, r1), "Tube with radius not exists");
        assertThrows(IllegalArgumentException.class, () -> new Tube(-1, r1), "Tube with a negative radius");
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


        //============== Boundary Values Tests ==================
        // TC02: Check if the normal vector is orthogonal to the tube's ray

        Vector normal = tube.getNormal(p);

        assertEquals(new Vector(0, 1, 0), normal, "The normal vector is incorrect");
    }
}