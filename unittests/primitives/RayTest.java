package primitives;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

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

    /**
     * Test method for {@link Ray#findClosestPoint(List)}.
     */
    @Test
    void testFindClosestPoint() {
        final Ray ray = new Ray(new Point(0, 0, 0), new Vector(1, 0, 0));
        final Point p1 = new Point(1, 0, 0);
        final Point p2 = new Point(2, 0, 0);
        final Point p3 = new Point(3, 0, 0);

        //============== Equivalence Partitions Tests ==============

        List<Point> case1 = List.of(p2, p1, p3);
        // TC01: middle point is closest
        assertEquals(p1, ray.findClosestPoint(case1), "Failed case 1: middle point is closest");

        //============== Boundary Values Test ==================

        //TC02: null list should return null
        assertNull(ray.findClosestPoint(null), "Failed case 2: null list should return null");

        //TC03: empty list should return null
        assertNull(ray.findClosestPoint(List.of()), "Failed case 3: empty list should return null");

        //TC04 :the first point is closest
        List<Point> case3 = List.of(p1, p2, p3);
        assertEquals(p1, ray.findClosestPoint(case3), "Failed case 4: first point is closest");

        //TC05: the last point is closest
        List<Point> case4 = List.of(p3, p2, p1);
        assertEquals(p1, ray.findClosestPoint(case4), "Failed case 5: last point is closest");
    }

}