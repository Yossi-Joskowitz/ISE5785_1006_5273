package renderer;

import primitives.Point;
import primitives.Ray;
import primitives.Vector;

import java.util.MissingResourceException;

import static primitives.Util.isZero;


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
     * The function that creates a ray from the camera to a specific pixel on the view plane.
     *
     * @param nX
     * @param nY
     * @param j
     * @param i
     * @return
     */
    public Ray constructRay(int nX, int nY, int j, int i) {
        return null;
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
            if (!isZero(camera.vTo.dotProduct(vUp)))
                throw new IllegalArgumentException("The two vectors are not orthogonal");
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
            return this;
        }

        public Camera build() {

            final String errorDesc = "Missing rendering data";

            if (camera.p0 == null)
                throw new MissingResourceException(errorDesc, "Camera", "The camera location is not set");
            if (camera.vTo == null)
                throw new MissingResourceException(errorDesc, "Camera", "The camera direction is not set");
            if (camera.vUp == null)
                throw new MissingResourceException(errorDesc, "Camera", "The camera up vector is not set");
            //if (camera.vRight == null)
            //    throw new MissingResourceException(errorDesc, "Camera", "The camera right vector is not set");
            if (camera.distance == 0)
                throw new MissingResourceException(errorDesc, "Camera", "The camera distance is not set");
            if (camera.width == 0 || camera.height == 0)
                throw new MissingResourceException(errorDesc, "Camera", "The camera size is not set");

            if (!isZero(camera.vTo.dotProduct(camera.vUp)) || !isZero(camera.vTo.dotProduct(camera.vRight)) || !isZero(camera.vUp.dotProduct(camera.vRight)))
                throw new IllegalArgumentException("The camera vectors are not orthogonal");

            if (camera.distance < 0 || camera.width < 0 || camera.height < 0)
                throw new IllegalArgumentException("The data is incorrect The distance and size must be positive.");

            // Normalize direction and up vectors
            camera.vTo = camera.vTo.normalize();
            camera.vUp = camera.vUp.normalize();

            // Compute right vector if not already set
            if (camera.vRight == null)
                camera.vRight = camera.vTo.crossProduct(camera.vUp).normalize();
            else
                camera.vRight = camera.vRight.normalize();

            // Recalculate exact vUp using vRight × vTo to ensure orthogonality
            camera.vUp = camera.vRight.crossProduct(camera.vTo).normalize();

            // Check orthogonality
            if (!isZero(camera.vTo.dotProduct(camera.vUp)) ||
                    !isZero(camera.vTo.dotProduct(camera.vRight)) ||
                    !isZero(camera.vUp.dotProduct(camera.vRight))) {
                throw new IllegalArgumentException("Camera vectors are not orthogonal.");
            }


            //if (isZero(camera.vTo.length()) || isZero(camera.vUp.length()) || isZero(camera.vRight.length()))
            //    throw new IllegalArgumentException("One of the vectors is zero");

            //if (!isZero(camera.vTo.length() - 1) || !isZero(camera.vUp.length() - 1) || !isZero(camera.vRight.length() - 1))
            //   throw new IllegalArgumentException("One of the vectors is not normalized");
            return camera;
            //return (Camera) camera.clone();
        }

    }
}
