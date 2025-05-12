package renderer;

import geometries.Intersectable;
import geometries.Plane;
import geometries.Sphere;
import geometries.Triangle;
import org.junit.jupiter.api.Test;
import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Integration tests between Camera and geometries (Sphere, Plane, Triangle).
 */
class CameraIntersectionsIntegrationTests {
    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    CameraIntersectionsIntegrationTests() {
    }

    /**
     * Number of pixels in the x direction
     */
    final private int nX = 3;
    /**
     * Number of pixels in the y direction
     */
    final private int nY = 3;

    /**
     * Camera builder for the tests
     */
    final private Camera.Builder cameraBuilder = Camera.getBuilder()
            .setVpDistance(1)
            .setDirection(new Vector(0, 0, -1), new Vector(0, 1, 0))
            .setVpSize(3, 3);


    /**
     * Count the number of intersections between a camera and a geometry.
     *
     * @param camera                The camera to use for intersection calculations.
     * @param geometry              The geometry to check for intersections.
     * @param expectedIntersections The expected number of intersections.
     */
    private void countIntersections(Camera camera, Intersectable geometry, int expectedIntersections) {
        int count = 0;
        for (int i = 0; i < nY; ++i) {
            for (int j = 0; j < nX; ++j) {
                Ray ray = camera.constructRay(nX, nY, j, i);
                var intersections = geometry.findIntersections(ray);
                if (intersections != null)
                    count += intersections.size();
            }
        }
        assertEquals(expectedIntersections, count, "Wrong number of sphere intersections");
    }

    /**
     * Integration test: camera and sphere
     */
    @Test
    public void testSphereIntersections() {
        Camera camera1 = cameraBuilder.setLocation(Point.ZERO).build();
        Camera camera2 = cameraBuilder.setLocation(new Point(0, 0, 0.5)).build();

        // TC01: Sphere is in front of the camera and only one ray integrates
        countIntersections(camera1, new Sphere(new Point(0, 0, -3), 1), 2);

        // TC02: Sphere is front the camera and all rays integrate
        countIntersections(camera2, new Sphere(new Point(0, 0, -2.5), 2.5), 18);

        // TC03: Sphere is in front of the camera and ten ray integrates
        countIntersections(camera2, new Sphere(new Point(0, 0, -2), 2), 10);

        // TC04: Sphere is inside the camera and there are 9 rays integrate
        countIntersections(camera1, new Sphere(new Point(0, 0, -1), 4), 9);

        // TC05: Sphere is behind of the camera and no ray integrates
        countIntersections(camera1, new Sphere(new Point(0, 0, 1), 0.5), 0);
    }

    /**
     * Integration test: camera and plane
     */
    @Test
    public void testPlaneIntersections() {
        Camera camera = cameraBuilder.setLocation(Point.ZERO).build();
        // TC01: Plane is orthogonal to vTo and in front of the camera – all 9 rays intersect
        countIntersections(camera, new Plane(new Point(0, 0, -5), new Vector(0, 0, 1)), 9);

        // TC02: Plane is at an angle – still all 9 rays intersect
        countIntersections(camera, new Plane(new Point(0, 0, -5), new Vector(0, 0.2, 1)), 9);

        // TC03: Plane is tilted such that only 6 rays intersect
        countIntersections(camera, new Plane(new Point(0, 0, -5), new Vector(1, 0, 1)), 6);

        // TC04: Plane is behind the camera – no ray intersects
        countIntersections(camera, new Plane(new Point(0, 0, 1), new Vector(0, 0, 1)), 0);
    }

    /**
     * Integration test: camera and triangle
     */
    @Test
    public void testTriangleIntersections() {
        Camera camera = cameraBuilder.setLocation(Point.ZERO).build();
        // TC01: Triangle is in front of the camera and one rays intersect
        countIntersections(camera, new Triangle(new Point(0, 1, -2), new Point(1, -1, -2), new Point(-1, -1, -2)), 1);
        // TC02: Triangle is in front of the camera and two rays intersect
        countIntersections(camera, new Triangle(new Point(0, 20, -2), new Point(1, -1, -2), new Point(-1, -1, -2)), 2);
        // TC03: Triangle is behind the camera – no ray intersects
        countIntersections(camera, new Triangle(new Point(0, 20, 2), new Point(1, -1, 2), new Point(-1, -1, 2)), 0);


    }
}
