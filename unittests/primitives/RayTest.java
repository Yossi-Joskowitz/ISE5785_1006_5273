package primitives;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Ray} class.
 * <p>
 * This class contains unit tests for the methods of the {@link Ray} class.
 * </p>
 */
class RayTest {

    /**
     * Test method for {@link Ray#getPoint(double)}.
     */
    @Test
    void getPoint() {
        Ray ray = new Ray(new Point(1, 2, 3), new Vector(1, 0, 0));

        // ============ Equivalence Partitions Tests ==============

        // TC01: t > 0 (Positive distance)
        Point p1 = ray.getPoint(5);
        assertEquals(new Point(6, 2, 3), p1, "Wrong point for positive t");

        // TC02: t < 0 (Negative distance)
        Point p2 = ray.getPoint(-2);
        assertEquals(new Point(-1, 2, 3), p2, "Wrong point for negative t");

        // =============== Boundary Values Test ==================

        // TC03: t == 0 (Starting point)
        Point p3 = ray.getPoint(0);
        assertEquals(new Point(1, 2, 3), p3, "Wrong point for t=0");
    }
}