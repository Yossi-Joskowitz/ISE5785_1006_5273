package geometries;

import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.List;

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

    /**
     * Test method for {@link Tube#findIntersections(Ray)}.
     */
    @Test
    void testFindIntersections() {
        final Tube tube = new Tube(1, new Ray(new Point(1, 0, 1), new Vector(0, 0, 1)));
        final Point gp1 = new Point(0.0651530771650466, 0.355051025721682, 0);
        final Point gp2 = new Point(1.53484692283495, 0.844948974278318, 0);
        final var exp = List.of(gp1, gp2);
        final Vector v310 = new Vector(3, 1, 0);
        final Vector v110 = new Vector(1, 1, 0);
        final Vector v100 = new Vector(1, 0, 0);
        final Vector v010 = new Vector(0, 1, 0);
        final Point pm100 = new Point(-1, 0, 0);
        final Point p100 = new Point(1, 0, 0);
        final Point p200 = new Point(2, 0, 0);

        // ============ Equivalence Partitions Tests ==============
        // TC01: Ray is outside and doesn't intersect the tube (0 points)
        assertNull(tube.findIntersections(new Ray(new Point(3, 0, 0), v110)), "Ray is outside the tube");

        // TC02: Ray crosses the tube (2 points)
        final var result1 = tube.findIntersections(new Ray(pm100, v310));
        assertNotNull(result1, "Can't be empty list");
        assertEquals(2, result1.size(), "Wrong number of points");
        assertEquals(exp, result1, "Ray crosses tube");

        // TC03: Ray starts inside the tube (1 point)
        final var result2 = tube.findIntersections(new Ray(new Point(1.5, 0, 0), v100));
        assertNotNull(result2, "Can't be empty list");
        assertEquals(1, result2.size(), "Wrong number of points");
        assertEquals(List.of(new Point(2, 0, 0)), result2, "Ray starts inside tube");

        // TC04: Ray starts after the tube (0 points)
        assertNull(tube.findIntersections(new Ray(new Point(3, 0, 0), v100)), "Ray's line out of tube");

        // =============== Boundary Values Tests ==================

        // Group 1: Ray is tangent to the tube

        // TC11: Ray is tangent to the tube, starts before point of tangency (no intersection)
        assertNull(tube.findIntersections(new Ray(new Point(2, -1, 0), v010)), "Ray is tangent to tube");

        // TC12: Ray is tangent to the tube, starts at point of tangency (no intersection)
        assertNull(tube.findIntersections(new Ray(new Point(2, 0, 0), v010)), "Ray is tangent at point");

        // TC13: Ray is tangent to the tube, starts after point of tangency (no intersection)
        assertNull(tube.findIntersections(new Ray(new Point(2, 1, 0), v010)), "Ray is tangent after point");

        // Group 2: Ray is orthogonal to the tube axis

        // TC21: Ray is orthogonal to the tube axis and intersects (2 points)
        final var result3 = tube.findIntersections(new Ray(new Point(0, 0.5, 1), v100));
        assertNotNull(result3, "Shouldn't be null");
        assertEquals(2, result3.size(), "Expected 2 intersection points");
        assertEquals(List.of(new Point(0.1339745962155614, 0.5, 1), new Point(1.8660254037844386, 0.5, 1)), result3, "Ray orthogonal to tube");

        // TC22: Ray is orthogonal to axis, starts inside (1 point)
        List<Point> result4 = tube.findIntersections(new Ray(new Point(1.5, 0.5, 1), v100));
        assertNotNull(result4, "Shouldn't be null");
        assertEquals(1, result4.size(), "Expected 1 intersection point");
        assertEquals(List.of(new Point(1.8660254037844386, 0.5, 1)), result4, "Ray orthogonal to tube");

        // TC23: Ray is orthogonal, starts at center under the ray(1 point)
        final var result5 = tube.findIntersections(new Ray(p100, v100));
        assertNotNull(result5, "Shouldn't be null");
        assertEquals(1, result5.size(), "Expected 2 intersection points");
        assertEquals(List.of(new Point(2, 0, 0)), result5, "Ray orthogonal to tube");

        // TC24: Ray is orthogonal, starts at center an the ray(1 point)
        final var result6 = tube.findIntersections(new Ray(new Point(1, 0, 2), v100));
        assertNotNull(result6, "Shouldn't be null");
        assertEquals(1, result6.size(), "Expected 2 intersection points");
        assertEquals(List.of(new Point(2, 0, 2)), result6, "Ray orthogonal to tube");

        // Group 3: Ray is parallel to the tube axis

        // TC31: Ray parallel to tube axis and outside (0 points)
        assertNull(tube.findIntersections(new Ray(new Point(3, 0, 0), new Vector(0, 0, 1))), "Ray is parallel and outside");

        // TC32: Ray parallel to axis, inside (0 points)
        assertNull(tube.findIntersections(new Ray(new Point(1.5, 0, -1), new Vector(0, 0, 1))), "Ray is parallel and inside tube — no intersection");

        // TC33: Ray parallel to axis, starts at center (0 points)
        assertNull(tube.findIntersections(new Ray(new Point(1, 0, 0), new Vector(0, 0, 1))), "Ray is parallel and at center");

        // TC34: Ray parallel to axis, starts at center of the axis and moves away (0 points)
        assertNull(tube.findIntersections(new Ray(new Point(1, 0, 2), new Vector(0, 0, 1))), "Ray is parallel and at center");

        // TC35: Ray parallel to axis, starts at center of the axis and goes to the other side of the axis(0 points)
        assertNull(tube.findIntersections(new Ray(new Point(1, 0, 2), new Vector(0, 0, -1))), "Ray is parallel and at center");

        // TC36: Ray parallel to axis and on the tube (0 points)
        assertNull(tube.findIntersections(new Ray(new Point(2, 0, 0), new Vector(0, 0, 1))), "Ray is parallel and on the tube");

        //TC37: Ray parallel to axis and on the tube goes to the other side of the axis(0 points)
        assertNull(tube.findIntersections(new Ray(new Point(2, 0, 2), new Vector(0, 0, -1))), "Ray is parallel and on the tube");

        // **** Group 4: Ray's line goes through the center of the tube

        // TC41: Ray starts before the tube (2 points)
        final var result7 = tube.findIntersections(new Ray(pm100, v100));
        assertNotNull(result7, "Can't be empty list");
        assertEquals(2, result7.size(), "Wrong number of points");
        assertEquals(List.of(Point.ZERO, p200), result7, "Ray starts before the tube");

        // TC42: Ray starts at tube and goes inside (1 points)
        final var result8 = tube.findIntersections(new Ray(p200, new Vector(-1, 0, 0)));
        assertNotNull(result8, "Can't be empty list");
        assertEquals(1, result8.size(), "Wrong number of points");
        assertEquals(List.of(Point.ZERO), result8, "Ray starts before the tube");

        // TC43: Ray starts inside (1 points)
        final var result9 = tube.findIntersections(new Ray(new Point(0.5, 0, 0), v100));
        assertNotNull(result9, "Can't be empty list");
        assertEquals(1, result9.size(), "Wrong number of points");
        assertEquals(List.of(p200), result9, "Ray starts inside tube");

        // TC44: Ray starts at the center (1 points)
        final var result10 = tube.findIntersections(new Ray(new Point(1, 0, 0), v100));
        assertNotNull(result10, "Can't be empty list");
        assertEquals(1, result10.size(), "Wrong number of points");
        assertEquals(List.of(p200), result10, "Ray starts at the center");

        // TC45: Ray starts at tube and goes outside (0 points)
        assertNull(tube.findIntersections(new Ray(p200, v100)), "Ray's line out of tube");

        // **** Group 5: Ray's line goes through the head of the axis

        // TC51: Ray starts before the tube (2 points)
        final var result11 = tube.findIntersections(new Ray(new Point(-1, 0, 1), v100));
        assertNotNull(result11, "Can't be empty list");
        assertEquals(2, result11.size(), "Wrong number of points");
        assertEquals(List.of(new Point(0, 0, 1), new Point(2, 0, 1)), result11, "Ray starts before the tube");

        // TC52: Ray starts at tube and goes inside (1 points)
        final var result12 = tube.findIntersections(new Ray(new Point(2, 0, 1), new Vector(-1, 0, 0)));
        assertNotNull(result12, "Can't be empty list");
        assertEquals(1, result12.size(), "Wrong number of points");
        assertEquals(List.of(new Point(0, 0, 1)), result12, "Ray starts before the tube");

        // TC53: Ray starts inside (1 points)
        final var result13 = tube.findIntersections(new Ray(new Point(0.5, 0, 1), v100));
        assertNotNull(result13, "Can't be empty list");
        assertEquals(1, result13.size(), "Wrong number of points");
        assertEquals(List.of(new Point(2, 0, 1)), result13, "Ray starts inside tube");

        // TC54: Ray starts at the center (1 points)
        final var result14 = tube.findIntersections(new Ray(new Point(1, 0, 1), v100));
        assertNotNull(result14, "Can't be empty list");
        assertEquals(1, result14.size(), "Wrong number of points");
        assertEquals(List.of(new Point(2, 0, 1)), result14, "Ray starts at the center");

        // TC55: Ray starts at tube and goes outside (0 points)
        assertNull(tube.findIntersections(new Ray(new Point(2, 0, 1), v100)), "Ray's line out of tube");


//        // TC01: Ray starts from the origin and is orthogonal to the tube axis (0°)
//        final var result15 = tube.findIntersections(new Ray(new Point(0, 0, 1), v010));
//        assertNotNull(result15, "Shouldn't be null");
//        assertEquals(2, result15.size(), "Expected 2 intersection points");
//
//        // TC02: Ray starts from the origin and is at a 45° angle with the tube axis
//        Ray r11 = new Ray(new Point(0, 0, 1), v110);  // Ray moves diagonally in XY plane
//        List<Point> result9 = tube.findIntersections(r11);
//        assertNotNull(result9, "Shouldn't be null");
//        assertEquals(2, result9.size(), "Expected 2 intersection points");
//
//        // TC03: Ray starts inside the tube and moves directly away from the axis (0°)
//        Ray r12 = new Ray(new Point(1.5, 0, 1), v010);  // Ray is inside and moves along Y axis
//        List<Point> result10 = tube.findIntersections(r12);
//        assertNotNull(result10, "Shouldn't be null");
//        assertEquals(1, result10.size(), "Expected 1 intersection point");
//
//        // TC04: Ray starts outside the tube an°d is at a 90 angle (perpendicular) to the tube axis
//        Ray r13 = new Ray(new Point(2, 0, 0), v010);  // Ray moves perpendicular to tube's axis
//        List<Point> result11 = tube.findIntersections(r13);
//        assertNotNull(result11, "Shouldn't be null");
//        assertEquals(1, result11.size(), "Expected 1 intersection point");
//
//        // TC05: Ray starts from the origin and is collinear (same direction) with the tube axis (0°)
//        Ray r14 = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));  // Ray along tube axis
//        List<Point> result12 = tube.findIntersections(r14);
//        assertNull(result12, "Should be null, no intersection when aligned with tube's axis");
//
//        // ============ Tests based on angles between vectors =====================
//
//        // TC11: Ray makes a 0° angle (parallel) with the tube axis (same direction)
//        Ray r15 = new Ray(new Point(0, 0, 0), new Vector(0, 0, 1));  // Parallel to tube's axis
//        List<Point> result13 = tube.findIntersections(r15);
//        assertNull(result13, "Should be null, no intersection for parallel rays");
//
//        // TC12: Ray makes a 90° angle with the tube axis (orthogonal to tube axis)
//        Ray r16 = new Ray(new Point(1.5, 1, 1), v010);  // Orthogonal ray starting inside the tube
//        List<Point> result14 = tube.findIntersections(r16);
//        assertNotNull(result14, "Shouldn't be null");
//        assertEquals(2, result14.size(), "Expected 2 intersection points");
//
//        // TC13: Ray makes an acute angle with the tube axis (less than 90°)
//        Ray r17 = new Ray(new Point(0.5, 0, 1), new Vector(0.5, 0.5, 1));  // Ray at acute angle
//        List<Point> result15 = tube.findIntersections(r17);
//        assertNotNull(result15, "Shouldn't be null");
//        assertEquals(2, result15.size(), "Expected 2 intersection points");
//
//        // TC14: Ray makes an obtuse angle with the tube axis (greater than 90°)
//        Ray r18 = new Ray(new Point(1.5, 0, 0), new Vector(0, -0.5, 0.5));  // Ray at obtuse angle
//        List<Point> result16 = tube.findIntersections(r18);
//        assertNotNull(result16, "Shouldn't be null");
//        assertEquals(2, result16.size(), "Expected 2 intersection points");
//
//        // TC15: Ray starts inside and makes a 90° angle to the tube axis (perpendicular)
//        Ray r19 = new Ray(new Point(1.5, 0, 1), new Vector(0, 1, 0));  // Perpendicular ray inside
//        List<Point> result17 = tube.findIntersections(r19);
//        assertNotNull(result17, "Shouldn't be null");
//        assertEquals(1, result17.size(), "Expected 1 intersection point");
//
//        // TC16: Ray makes a 180° angle (opposite direction) to the tube axis
//        Ray r20 = new Ray(new Point(1.5, 0, 1), new Vector(0, 0, -1));  // Opposite direction to tube axis
//        List<Point> result18 = tube.findIntersections(r20);
//        assertNull(result18, "Should be null, no intersection for opposite direction");
    }


}