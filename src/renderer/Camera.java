package renderer;

import primitives.*;
import scene.Scene;

import java.util.LinkedList;
import java.util.MissingResourceException;
import java.util.stream.IntStream;

import static java.lang.Math.*;
import static primitives.Util.*;
import static renderer.PixelManager.Pixel;

/**
 * The Camera class represents a camera in 3D space.
 */
public class Camera implements Cloneable {
    /**
     * The point in 3D space where the camera is located.
     */
    private Point p0;
    /**
     * The direction vector of the camera.
     */
    private Vector vTo;
    /**
     * The up vector of the camera.
     */
    private Vector vUp;
    /**
     * The right vector of the camera.
     */
    private Vector vRight;
    /**
     * The center of the view plane.
     */
    private Point viewPlaneCenter;
    /**
     * The distance from the camera to the view plane.
     */
    private double distance = 0;
    /**
     * The width of the view plane.
     */
    private double width = 0;
    /**
     * The height of the view plane.
     */
    private double height = 0;

    /**
     * The number of pixels in the x direction (width of the view plane).
     */
    private int nX = 1;

    /**
     * The number of pixels in the y direction (height of the view plane).
     */
    private int nY = 1;

    /**
     * The image writer for rendering the scene.
     */
    private ImageWriter imageWriter = null;

    /**
     * The ray tracer for rendering the scene.
     */
    private RayTracerBase rayTracer = null;

    /**
     * The number of threads to be used for rendering.
     */
    private int threadsCount = 0;

    /**
     * The number of spare threads to keep available for rendering.
     */
    private static final int SPARE_THREADS = 2;

    /**
     * The interval for printing debug information.
     */
    private double printInterval = 0;

    /**
     * The pixel manager for managing pixel rendering.
     */
    private PixelManager pixelManager;

    /**
     * Default constructor for Camera class.
     */
    private Camera() {
    }

    /**
     * returns a new instance of the Builder class.
     *
     * @return a new instance of the Builder class.
     */
    public static Builder getBuilder() {
        return new Builder();
    }

    /**
     * Returns a new instance of the Builder class with the given camera.
     *
     * @param oldCamera The camera to be used as a template for the new Builder.
     * @return A new instance of the Builder class.
     */
    public static Builder getBuilder(Camera oldCamera) {
        return new Builder(oldCamera);
    }

    /**
     * Constructs a ray from the camera through the center of a given pixel in the view plane.
     *
     * @param nX The number of pixels in the x direction (width of the view plane).
     * @param nY The number of pixels in the y direction (height of the view plane).
     * @param j  The pixel index in the x direction (horizontal index).
     * @param i  The pixel index in the y direction (vertical index).
     * @return A ray from the camera through the center of the specified pixel in the view plane.
     */
    public Ray constructRay(int nX, int nY, int j, int i) {
        double rX = width / nX;
        double rY = height / nY;

        double xJ = (j - (nX - 1) / 2d) * rX;
        double yI = -(i - (nY - 1) / 2d) * rY;

        Point pij = viewPlaneCenter;
        if (!isZero(xJ))
            pij = pij.add(vRight.scale(xJ));
        if (!isZero(yI))
            pij = pij.add(vUp.scale(yI));

        return new Ray(p0, pij.subtract(p0));
    }

    /**
     * Renders the image by casting rays from the camera through each pixel in the view plane.
     *
     * @return The Camera object for method chaining.
     */
    public Camera renderImage() {
        pixelManager = new PixelManager(nY, nX, printInterval);
        return switch (threadsCount) {
            case 0 -> renderImageNoThreads();
            case -1 -> renderImageStream();
            default -> renderImageRawThreads();
        };
    }

    /**
     * Renders the image using parallel streams.
     *
     * @return The Camera object for method chaining.
     */
    private Camera renderImageStream() {
        IntStream.range(0, nY).parallel()
                .forEach(i -> IntStream.range(0, nX).parallel()
                        .forEach(j -> castRay(j, i)));
        return this;
    }

    /**
     * Renders the image without using threads.
     *
     * @return The Camera object for method chaining.
     */
    private Camera renderImageNoThreads() {
        for (int i = 0; i < nY; ++i) {
            for (int j = 0; j < nX; ++j)
                castRay(j, i);
        }
        return this;
    }

    /**
     * Renders the image using multiple threads.
     *
     * @return The Camera object for method chaining.
     */
    private Camera renderImageRawThreads() {
        var threads = new LinkedList<Thread>();
        while (threadsCount-- > 0)
            threads.add(new Thread(() -> {
                Pixel pixel;
                while ((pixel = pixelManager.nextPixel()) != null)
                    castRay(pixel.col(), pixel.row());
            }));
        for (var thread : threads) thread.start();
        try {
            for (var thread : threads) thread.join();
        } catch (InterruptedException ignored) {
        }
        return this;
    }

    /**
     * Prints a grid on the image with the specified interval and color.
     *
     * @param interval The interval between grid lines.
     * @param color    The color of the grid lines.
     * @return The Camera object for method chaining.
     */
    public Camera printGrid(int interval, Color color) {
        if (interval <= 0)
            throw new IllegalArgumentException("Interval must be positive");

        for (int i = 0; i < nY; ++i) {
            for (int j = 0; j < nX; ++j) {
                if (i % interval == 0 || j % interval == 0)
                    imageWriter.writePixel(j, i, color);
            }
        }
        return this;
    }

    /**
     * Writes the image to a file with the specified name.
     *
     * @param name The name of the file to write the image to.
     * @return The Camera object for method chaining.
     */
    public Camera writeToImage(String name) {
        imageWriter.writeToImage(name);
        return this;
    }

    /**
     * Casts a ray from the camera through a pixel in the view plane and writes the color to the image.
     *
     * @param j The pixel index in the x direction (horizontal index).
     * @param i The pixel index in the y direction (vertical index).
     */
    private void castRay(int j, int i) {
        Ray ray = constructRay(nX, nY, j, i);
        Color color = rayTracer.traceRay(ray);
        imageWriter.writePixel(j, i, color);
        pixelManager.pixelDone();
    }

    /**
     * The Builder class for the Camera class.
     */
    public static class Builder {
        /**
         * The Camera object in the Builder class
         */
        final private Camera camera;

        /**
         * Constructor for the Builder class.
         */
        public Builder() {
            camera = new Camera();
        }

        /**
         * Constructor for the Builder class with an existing camera.
         *
         * @param oldCamera The existing camera to be used as a template.
         */
        public Builder(Camera oldCamera) {
            try {
                camera = (Camera) oldCamera.clone();
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

        /**
         * Sets the location of the camera.
         *
         * @param p0 The point in 3D space where the camera is located.
         * @return The Builder object for method chaining.
         */
        public Builder setLocation(Point p0) {
            camera.p0 = p0;
            return this;
        }

        /**
         * Sets the direction vector of the camera which accepts two vectors.
         *
         * @param vTo The direction vector of the camera To.
         * @param vUp The direction vector of the camera Up.
         * @return The Builder object for method chaining.
         */
        public Builder setDirection(Vector vTo, Vector vUp) {
            if (!isZero(vTo.dotProduct(vUp)))
                throw new IllegalArgumentException("The two vectors are not orthogonal");
            camera.vTo = vTo.normalize();
            camera.vUp = vUp.normalize();
            camera.vRight = vTo.crossProduct(vUp).normalize();
            return this;
        }

        /**
         * Sets the direction vector of the camera which receives one point and a vector.
         *
         * @param p   The point in 3D space where the Point center of the view plane.
         * @param vUp The direction vector of the camera Up.
         * @return The Builder object for method chaining.
         */
        public Builder setDirection(Point p, Vector vUp) {
            camera.vTo = p.subtract(camera.p0).normalize();
            camera.vRight = camera.vTo.crossProduct(vUp).normalize();
            camera.vUp = camera.vRight.crossProduct(camera.vTo).normalize();
            return this;
        }

        /**
         * Sets the direction vector of the camera which gets one point.
         *
         * @param p The point in 3D space where the Point center of the view plane.
         * @return The Builder object for method chaining.
         */
        public Builder setDirection(Point p) {
            camera.vTo = p.subtract(camera.p0).normalize();
            camera.vRight = camera.vTo.crossProduct(new Vector(0, 1, 0)).normalize();
            camera.vUp = camera.vRight.crossProduct(camera.vTo).normalize();
            return this;
        }

        /**
         * Sets the size of the view plane.
         *
         * @param width  The width of the view plane.
         * @param height The height of the view plane.
         * @return The Builder object for method chaining.
         */
        public Builder setVpSize(double width, double height) {
            camera.width = width;
            camera.height = height;
            return this;
        }

        /**
         * Sets the distance from the camera to the view plane.
         *
         * @param distance The distance from the camera to the view plane.
         * @return The Builder object for method chaining.
         */
        public Builder setVpDistance(double distance) {
            camera.distance = distance;
            return this;
        }

        /**
         * Sets the resolution of the view plane.
         *
         * @param nX The number of pixels in the x direction.
         * @param nY The number of pixels in the y direction.
         * @return The Builder object for method chaining.
         */
        public Builder setResolution(int nX, int nY) {
            camera.nX = nX;
            camera.nY = nY;
            return this;
        }

        /**
         * Sets the ray tracer for the camera.
         *
         * @param scene The scene to be rendered.
         * @param type  The type of ray tracer to be used.
         * @return The Builder object for method chaining.
         */
        public Builder setRayTracer(Scene scene, RayTracerType type) {
            if (type == RayTracerType.SIMPLE) {
                camera.rayTracer = new SimpleRayTracer(scene);
            } else {
                camera.rayTracer = null;
            }
            return this;
        }

        /**
         * moves the camera by a given vector.
         *
         * @param moveVector The vector to move the camera.
         * @return The Builder object for method chaining.
         */
        public Builder moveCamera(Vector moveVector) {
            camera.p0 = camera.p0.add(moveVector);
            return setDirection(camera.viewPlaneCenter);
        }

        /**
         * Rotates the camera around the vTo vector by a given angle in degrees.
         *
         * @param angleDegrees The angle in degrees to rotate the camera.
         * @return The Builder object for method chaining.
         */
        public Builder rotateCamera(double angleDegrees) {
            double angleMod360 = ((angleDegrees % 360) + 360) % 360;
            Vector tempVector;
            switch ((int) angleMod360) {
                case 0:
                    break;
                case 90:
                    tempVector = camera.vUp;
                    camera.vUp = camera.vRight;
                    camera.vRight = tempVector.scale(-1);
                    break;
                case 180:
                    camera.vUp = camera.vUp.scale(-1);
                    camera.vRight = camera.vRight.scale(-1);
                    break;
                case 270:
                    tempVector = camera.vRight;
                    camera.vRight = camera.vUp;
                    camera.vUp = tempVector.scale(-1);
                    break;
                default:
                    double angle = toRadians(angleMod360);
                    camera.vUp = camera.vUp.scale(cos(angle)).add(camera.vRight.scale(sin(angle))).normalize();
                    camera.vRight = camera.vTo.crossProduct(camera.vUp).normalize();
            }
            return this;
        }

        /**
         * Sets the number of threads to be used for rendering.
         *
         * @param threads The number of threads to be used for rendering.
         * @return The Builder object for method chaining.
         */
        public Builder setMultithreading(int threads) {
            if (threads < -3) throw new IllegalArgumentException("Threads must be-2 or higher");
            if (threads == -2) {
                int cores = Runtime.getRuntime().availableProcessors() - SPARE_THREADS;
                camera.threadsCount = cores <= 2 ? 1 : cores;
            } else
                camera.threadsCount = threads;
            return this;
        }

        /**
         * Sets the interval for printing debug information.
         *
         * @param interval The interval in seconds for printing debug information.
         * @return The Builder object for method chaining.
         */
        public Builder setDebugPrint(double interval) {
            if (interval < 0) throw new IllegalArgumentException("Interval must be positive");
            camera.printInterval = interval;
            return this;
        }

        /**
         * Builds the Camera object.
         *
         * @return The camera object.
         */
        public Camera build() {

            final String errorDesc = "Missing rendering data";

            if (camera.p0 == null)
                throw new MissingResourceException(errorDesc, "Camera", "The camera location is not set");
            if (camera.vTo == null)
                throw new MissingResourceException(errorDesc, "Camera", "The camera direction is not set");
            if (camera.vUp == null)
                throw new MissingResourceException(errorDesc, "Camera", "The camera up vector is not set");
            if (camera.vRight == null)
                throw new MissingResourceException(errorDesc, "Camera", "The camera right vector is not set");

            if (!isZero(camera.vTo.dotProduct(camera.vUp)) || !isZero(camera.vTo.dotProduct(camera.vRight)) || !isZero(camera.vUp.dotProduct(camera.vRight)))
                throw new IllegalArgumentException("The camera vectors are not orthogonal");

            if (!isZero(camera.vTo.length() - 1) || !isZero(camera.vUp.length() - 1) || !isZero(camera.vRight.length() - 1))
                throw new IllegalArgumentException("vTo, vUp and vRight must be normalized");

            if (alignZero(camera.distance) <= 0 || alignZero(camera.width) <= 0 || alignZero(camera.height) <= 0)
                throw new IllegalArgumentException("The data is incorrect The distance and size must be positive.");

            if (camera.nX <= 0 || camera.nY <= 0)
                throw new IllegalArgumentException("The data is incorrect The resolution must be positive.");

            camera.viewPlaneCenter = camera.p0.add(camera.vTo.scale(camera.distance));

            camera.imageWriter = new ImageWriter(camera.nX, camera.nY);

            camera.rayTracer = camera.rayTracer == null ? new SimpleRayTracer(null) : camera.rayTracer;
            try {
                return (Camera) camera.clone();
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
