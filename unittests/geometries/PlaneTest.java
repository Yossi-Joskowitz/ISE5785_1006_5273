package geometries;

import primitives.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;


class PlaneTest {

    /**
     * Delta value for accuracy when comparing the numbers of type 'double' in
     * assertEquals
     */
    private static final double DELTA = 0.000001;

    /**
     * Test plane for the test cases
     */
    Plane p = new Plane(new Point(1, 2, 3), new Point(4, 5, 6), new Point(7, 8, 9));

    /**
     * Test point for the test cases
     */
    Point p1 = new Point(2,0,0);

    /**
     * Test point for the test cases
     */
    Point p2 = new Point(0,2,0);


    /**
     * Test method for {@link Plane#Plane(Point, Point, Point)}.
     */
    @Test
    void testConstructorWhitPoints() {
        // ============ Equivalence Partitions Tests ==============

        // TC01: Simple test
        assertDoesNotThrow(() -> new Plane(p1,p2, Point.ZERO), "Failed constructing a correct plane");

        Vector v1 = p2.subtract(p1);
        Vector v2 = Point.ZERO.subtract(p1);
        Vector n = v1.crossProduct(v2);

        // TC02: Checking if thr nurmal is correct
        assertEquals(1, n.length(),DELTA, "The nurmal is not whit the correct length");
        assertEquals(0, n.dotProduct(v1), DELTA, "The nurmal is not whit the correct direction");
        assertEquals(0, n.dotProduct(v2), DELTA, "The nurmal is not whit the correct direction");


        // =============== Boundary Values Tests ==================

        // TC02: Points are on the same line
        assertThrows(IllegalArgumentException.class, () -> new Plane(new Point(1, 2, 3), p1,p1), "Plane was created with points on the same line");
        assertThrows(IllegalArgumentException.class, () -> new Plane(p1,p1,p2), "Plane was created with points on the same line");
    }



    @Test
    void getNormal() {
        // ============ Equivalence Partitions Tests ==============

    }
}