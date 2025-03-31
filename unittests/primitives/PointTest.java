package primitives;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PointTest {

    @Test
    void add() {
        // Arrange
        Point p1 = new Point(1, 2, 3);
        Vector v1 = new Vector(1, 2, 3);
        Point expected = new Point(2, 4, 6);

        // Act
        Point result = p1.add(v1);

        // Assert
        assertEquals(expected, result);
    }

    @Test
    void subtract() {
    }

    @Test
    void distanceSquared() {
    }

    @Test
    void distance() {
    }
}