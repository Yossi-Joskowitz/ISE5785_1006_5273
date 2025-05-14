package primitives;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Vector} class.
 * <p>
 * This class contains unit tests for the methods of the {@link Vector} class.
 * </p>
 */
class VectorTest {
    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    VectorTest() {
    }

    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in
     * assertEquals
     */
    private static final double DELTA = 0.000001;

    /**
     * Test vector for the test cases
     */
    private static final Vector v = new Vector(1, 2, 3);


    /**
     * Test method for {@link Vector#Vector(double, double, double)}.
     */
    @Test
    void testConstructor() {
        // ============ Equivalence Partitions Tests ==============

        // TC01: Simple test
        assertDoesNotThrow(() -> new Vector(1, 2, 3), "Failed constructing a correct vector");

        // =============== Boundary Values Tests ==================

        // TC02: Zero vector
        assertThrows(IllegalArgumentException.class, () -> new Vector(0, 0, 0), "Zero vector was created");
    }


    /**
     * Test method for {@link Vector#Vector(Double3)}.
     */
    @Test
    void testConstructorDouble3() {
        // ============ Equivalence Partitions Tests ==============

        // TC01: Simple test
        assertDoesNotThrow(() -> new Vector(new Double3(1, 2, 3)), "Failed constructing a correct vector");

        // =============== Boundary Values Tests ==================

        // TC02: Zero vector
        assertThrows(IllegalArgumentException.class, () -> new Vector(new Double3(0, 0, 0)), "Zero vector was created");
    }


    /**
     * Test method for {@link Vector#Vector(double, double, double)}.
     */
    @Test
    void testAdd() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test

        assertEquals(new Vector(5, 7, 9), v.add(new Vector(4, 5, 6)), "Add method failed for simple case");

        // =============== Boundary Values Tests ==================
        // TC02: Adding a negative vector
        assertThrows(IllegalArgumentException.class, () -> v.add(new Vector(-1, -2, -3)), "Adding a negative vector did not throw an exception");
    }


    /**
     * Test method for {@link Vector#subtract(Point)}.
     */
    @Test
    void testSubtract() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test
        assertEquals(new Vector(-3, -3, -3), v.subtract(new Vector(4, 5, 6)), "Subtract method failed for simple case");

        // =============== Boundary Values Tests ==================
        // TC02: Subtracting the same vector
        assertThrows(IllegalArgumentException.class, () -> v.subtract(v), "Subtracting a negative vector did not throw an exception");
    }

    /**
     * Test method for {@link Vector#scale(double)}.
     * This test covers scaling a vector by a scalar value.
     */
    @Test
    void testScale() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Scaling a vector by a positive scalar
        assertEquals(new Vector(2, 4, 6), v.scale(2), "Vector scaling by positive scalar failed");

        // TC02: Scaling a vector by a negative scalar
        assertEquals(new Vector(-2, -4, -6), v.scale(-2), "Vector scaling by negative scalar failed");
    }


    /**
     * Test method for {@link Vector#dotProduct(Vector)}.
     */
    @Test
    void testDotProduct() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test
        assertEquals(32, v.dotProduct(new Vector(4, 5, 6)), DELTA, "Dot product failed for simple case");

        // =============== Boundary Values Tests ==================

        // TC02: Two vectors are orthogonal to each other
        assertEquals(0, v.dotProduct(new Vector(0, -3, 2)), DELTA, "Dot product failed for orthogonal vectors");

        // TC03:One vector is the unit vector.
        assertEquals(1, v.dotProduct(new Vector(1, 0, 0)), DELTA, "Dot product failed for unit vector");
    }


    /**
     * Test method for {@link Vector#crossProduct(Vector)}.
     * This test checks the correctness of the cross product operation, including both
     * valid operations and exceptions thrown for invalid (parallel) vectors.
     */
    @Test
    void testCrossProduct() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test
        assertEquals(new Vector(-3, 6, -3), v.crossProduct(new Vector(4, 5, 6)), "Cross product failed for simple case");

        // =============== Boundary Values Tests ==================

        // TC02: Two vectors are parallel to each other whitout being the same
        assertThrows(IllegalArgumentException.class, () -> v.crossProduct(new Vector(2, 4, 6)), "crossProduct() for parallel vectors does not throw an exception");

        // TC03: The same vector
        assertThrows(IllegalArgumentException.class, () -> v.crossProduct(v), "crossProduct() for parallel vectors does not throw an exception");

        // TC04: The same vector opposite direction
        assertThrows(IllegalArgumentException.class, () -> v.crossProduct(new Vector(-1, -2, -3)), "crossProduct() for parallel vectors does not throw an exception");

        // TC04: Opposite direction not the same size
        assertThrows(IllegalArgumentException.class, () -> v.crossProduct(new Vector(-2, -4, -6)), "crossProduct() for parallel vectors does not throw an exception");
    }

    /**
     * Test method for {@link Vector#lengthSquared()}.
     * This test checks the squared length (magnitude) of a vector.
     */
    @Test
    void testLengthSquared() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test
        assertEquals(14, v.lengthSquared(), DELTA, "Length squared failed for simple case");
    }


    /**
     * Test method for {@link Vector#length()}.
     * This test checks the length (magnitude) of a vector.
     */
    @Test
    void testLength() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test
        assertEquals(Math.sqrt(14), v.length(), DELTA, "Length failed for simple case");
    }

    /**
     * Test method for {@link Vector#normalize()}.
     * This test verifies the normalization of a vector,
     * ensuring it is unit-length and parallel to the original vector.
     */
    @Test
    void testNormalize() {
        // ============ Equivalence Partitions Tests ==============
        // TC01: Simple test
        assertEquals(new Vector(1 / Math.sqrt(14), 2 / Math.sqrt(14), 3 / Math.sqrt(14)), v.normalize(), "Normalization failed for simple case");


        // =============== Boundary Values Tests ==================
        // TC02: Test correct normalization result
        Vector result = v.normalize();
        // test the length = 1
        assertEquals(1, result.length(), "Normalization failed for simple case");
        // test that the vectors are co-lined
        assertThrows(IllegalArgumentException.class, () -> v.crossProduct(result), "The normalized vector is not parallel to the original one");
        //the normalized vector is in the same direction to the original one
        assertTrue(v.dotProduct(result) > 0, "The normalized vector is opposite to the original one");
    }

}