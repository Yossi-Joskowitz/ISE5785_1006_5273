package renderer;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

import java.util.List;

/**
 * Unit tests for the GridRayTracer class.
 */
public class GridRayTracerTest {

    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    public GridRayTracerTest() {
    }

    /**
     * Scene for the tests
     */
    private final Scene scene = new Scene("Test scene")
            .setBackground(new Color(20, 20, 40))
            .setGeometries(new Geometries(
                    new Cylinder(300, 70, new Ray(new Point(0, -350, 200), new Vector(0, 1, 0)))
                            .setEmission(new Color(20, 20, 20))
                            .setMaterial(new Material().setKD(0.3).setKS(0.6).setShininess(150).setKR(0.6)),

                    new Sphere(new Point(0, 0, 200), 50d)
                            .setEmission(new Color(30, 30, 60))
                            .setMaterial(new Material().setKD(0.2).setKS(0.5).setShininess(300).setKT(0.8)),

                    new Cylinder(320, 50, new Ray(new Point(150, -360, -50), new Vector(0, 1, 0)))
                            .setEmission(new Color(20, 20, 20))
                            .setMaterial(new Material().setKD(0.3).setKS(0.6).setShininess(150).setKR(0.6)),

                    new Sphere(new Point(150, 0, -50), 40)
                            .setEmission(new Color(10, 10, 10))
                            .setMaterial(new Material().setKD(0.3).setKS(0.7).setShininess(100).setKR(0.5)),

                    new Sphere(new Point(-100, 50, 80), 30)
                            .setEmission(new Color(0, 200, 150))
                            .setMaterial(new Material().setKD(0.4).setKS(0.4).setShininess(80)),

                    new Plane(new Point(0, 0, -1000), new Vector(0, 0, 1))
                            .setEmission(new Color(20, 20, 20))
                            .setMaterial(new Material().setKD(0.2).setKS(0.5).setShininess(300).setKR(1.0)),

                    new Sphere(new Point(0, 0, 200), 15)
                            .setEmission(new Color(200, 0, 100))
                            .setMaterial(new Material().setKD(0.3).setKS(0.4).setShininess(150))))

            .setAmbientLight(new AmbientLight(new Color(0, 0, 50)))

            .setLights(List.of(
                    new SpotLight(new Color(700, 300, 0), new Point(-200, -200, 400), new Vector(1, 0.8, -1))
                            .setKl(0.0003).setKq(0.0000005),

                    new SpotLight(new Color(0, 400, 800), new Point(200, 100, 300), new Vector(-1, -0.5, -1))
                            .setKl(0.0003).setKq(0.0000005),

                    new SpotLight(new Color(300, 400, 0), new Point(100, 100, 300), new Vector(0.2, 0.5, -1))
                            .setKl(0.0003).setKq(0.0000005),

                    new PointLight(new Color(200, 50, 100), new Point(-50, 0, 500))
                            .setKl(0.0004).setKq(0.0000006)
            ));

    /**
     * A complex scene with a variety of geometries and lights
     */
    private final Camera camera = Camera.getBuilder()
            .setLocation(new Point(0, 120, 1000))
            .setDirection(Point.ZERO)
            .setVpDistance(400)
            .setVpSize(250, 250)
            .setResolution(600, 600)
            .setMultithreading(-1)
            .setDebugPrint(1)
            .build();

    /**
     * A picture of a few geometries with a few lights
     */
    @Test
    void fewGeometriesSimpleRay() {
        Camera simpleCamera = Camera.getBuilder(camera).setRayTracer(scene, RayTracerType.SIMPLE).build();
        simpleCamera.renderImage()
                .writeToImage("fewGeometriesSimpleRay");
    }

    /**
     * A picture of a few geometries with a few lights using grid ray tracing
     */
    @Test
    void fewGeometriesGridRay() {
        Camera gridCamera = Camera.getBuilder(camera).setRayTracer(scene, RayTracerType.GRID).build();
        gridCamera.renderImage()
                .writeToImage("fewGeometriesGridRay");
    }
}
