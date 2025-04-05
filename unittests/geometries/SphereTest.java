package geometries;

import org.junit.jupiter.api.Test;
import primitives.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test class for {@link Sphere}.
 * <p>
 * This class contains unit tests for the methods of the {@link Sphere} class.
 * It includes tests for the constructor of the sphere and the {@link Sphere#getNormal(Point)} method.
 * The tests cover valid and invalid inputs, as well as boundary conditions.
 */
class SphereTest {

    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in
     * assertEquals
     */
    private static final double DELTA = 0.000001;

    /**
     * Test method for {@link Sphere#Sphere(Point, double)} constructor.
     * This test verifies correct behavior when constructing a Sphere with valid and invalid radii.
     */
    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Testing the constructor of the sphere
        assertDoesNotThrow(() -> new Sphere(new Point(0, 0, 0), 1), "Failed constructing a correct sphere");
        //TC02: Testing the sphere that was radius is 0 or negative
        assertThrows(IllegalArgumentException.class, () -> new Sphere(new Point(0, 0, 0), 0), "Failed constructing a correct sphere");
        assertThrows(IllegalArgumentException.class, () -> new Sphere(new Point(0, 0, 0), -1), "Failed constructing a correct sphere");
    }

    /**
     * Test method for {@link geometries.Sphere#getNormal(primitives.Point)}.
     */
    @Test
    void testGetNormal() {
        // ============ Equivalence Partitions Tests ==============

        Sphere sphere = new Sphere(new Point(0, 0, 0), 5);
        Point p = new Point(0, 5, 0);

        //TC01: Testing the getNormal in the sphere
        assertDoesNotThrow(() -> sphere.getNormal(p), "ERROR: getNormal of sphere doesn't throw if the point is the center");

        // Compute the normal
        Vector normal = sphere.getNormal(p);

        // TC02: Check if the normal vector has a unit length (should be 1)
        assertEquals(1, normal.length(), DELTA, "The normal vector is not unit length");

        // TC03: Check if the normal vector is perpendicular to the sphere's radius
        assertEquals(new Vector(0, 1, 0), normal, "The normal vector is incorrect");
    }
}