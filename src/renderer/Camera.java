package renderer;

import primitives.Point;
import primitives.Ray;
import primitives.Vector;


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
        final private Camera camera;

        /**
         * Constructor for the Builder class.
         */
        public Builder() {
            camera = new Camera();
        }
    }
}
