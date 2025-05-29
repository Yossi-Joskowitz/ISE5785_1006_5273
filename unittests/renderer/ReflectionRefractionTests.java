package renderer;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

import java.util.List;

import static java.awt.Color.*;

/**
 * Tests for reflection and transparency functionality, test for partial
 * shadows
 * (with transparency)
 *
 * @author Dan Zilberstein
 */
class ReflectionRefractionTests {
    /**
     * Default constructor to satisfy JavaDoc generator
     */
    ReflectionRefractionTests() { /* to satisfy JavaDoc generator */ }

    /**
     * Scene for the tests
     */
    private final Scene scene = new Scene("Test scene");
    /**
     * Camera builder for the tests with triangles
     */
    private final Camera.Builder cameraBuilder = Camera.getBuilder()     //
            .setRayTracer(scene, RayTracerType.SIMPLE);

    /**
     * Produce a picture of a sphere lighted by a spotlight
     */
    @Test
    void twoSpheres() {
        scene.geometries.add( //
                new Sphere(new Point(0, 0, -50), 50d).setEmission(new Color(BLUE)) //
                        .setMaterial(new Material().setKD(0.4).setKS(0.3).setShininess(100).setKT(0.3)), //
                new Sphere(new Point(0, 0, -50), 25d).setEmission(new Color(RED)) //
                        .setMaterial(new Material().setKD(0.5).setKS(0.5).setShininess(100))); //
        scene.lights.add( //
                new SpotLight(new Color(1000, 600, 0), new Point(-100, -100, 500), new Vector(-1, -1, -2)) //
                        .setKl(0.0004).setKq(0.0000006));

        cameraBuilder
                .setLocation(new Point(0, 0, 1000)) //
                .setDirection(Point.ZERO, Vector.AXIS_Y) //
                .setVpDistance(1000).setVpSize(150, 150) //
                .setResolution(500, 500) //
                .setMultithreading(-1)
                .setDebugPrint(0)
                .build() //
                .renderImage() //
                .writeToImage("refractionTwoSpheres");
    }

    /**
     * Produce a picture of a sphere lighted by a spotlight
     */
    @Test
    void twoSpheresOnMirrors() {
        scene.geometries.add( //
                new Sphere(new Point(-950, -900, -1000), 400d).setEmission(new Color(0, 50, 100)) //
                        .setMaterial(new Material().setKD(0.25).setKS(0.25).setShininess(20) //
                                .setKT(new Double3(0.5, 0, 0))), //
                new Sphere(new Point(-950, -900, -1000), 200d).setEmission(new Color(100, 50, 20)) //
                        .setMaterial(new Material().setKD(0.25).setKS(0.25).setShininess(20)), //
                new Triangle(new Point(1500, -1500, -1500), new Point(-1500, 1500, -1500), //
                        new Point(670, 670, 3000)) //
                        .setEmission(new Color(20, 20, 20)) //
                        .setMaterial(new Material().setKR(1)), //
                new Triangle(new Point(1500, -1500, -1500), new Point(-1500, 1500, -1500), //
                        new Point(-1500, -1500, -2000)) //
                        .setEmission(new Color(20, 20, 20)) //
                        .setMaterial(new Material().setKR(new Double3(0.5, 0, 0.4))));
        scene.setAmbientLight(new AmbientLight(new Color(26, 26, 26)));
        scene.lights.add(new SpotLight(new Color(1020, 400, 400), new Point(-750, -750, -150), new Vector(-1, -1, -4)) //
                .setKl(0.00001).setKq(0.000005));

        cameraBuilder
                .setLocation(new Point(0, 0, 10000)) //
                .setDirection(Point.ZERO, Vector.AXIS_Y) //
                .setVpDistance(10000).setVpSize(2500, 2500) //
                .setResolution(500, 500) //
                .setMultithreading(-1)
                .setDebugPrint(0)
                .build() //
                .renderImage() //
                .writeToImage("reflectionTwoSpheresMirrored");
    }

    /**
     * Produce a picture of two triangles lighted by a spotlight with a partially
     * transparent Sphere producing partial shadow
     */
    @Test
    void trianglesTransparentSphere() {
        scene.geometries.add(
                new Triangle(new Point(-150, -150, -115), new Point(150, -150, -135),
                        new Point(75, 75, -150))
                        .setMaterial(new Material().setKD(0.5).setKS(0.5).setShininess(60)),
                new Triangle(new Point(-150, -150, -115), new Point(-70, 70, -140), new Point(75, 75, -150))
                        .setMaterial(new Material().setKD(0.5).setKS(0.5).setShininess(60)),
                new Sphere(new Point(60, 50, -50), 30d).setEmission(new Color(BLUE))
                        .setMaterial(new Material().setKD(0.2).setKS(0.2).setShininess(30).setKT(0.6)));
        scene.setAmbientLight(new AmbientLight(new Color(38, 38, 38)));
        scene.lights.add(
                new SpotLight(new Color(700, 400, 400), new Point(60, 50, 0), new Vector(0, 0, -1))
                        .setKl(4E-5).setKq(2E-7));

        cameraBuilder
                .setLocation(new Point(0, 0, 1000)) //
                .setDirection(Point.ZERO, Vector.AXIS_Y) //
                .setVpDistance(1000).setVpSize(200, 200) //
                .setResolution(600, 600) //
                .build() //
                .renderImage() //
                .writeToImage("refractionShadow");
    }

    /**
     * A picture of a few geometries with a few lights
     */
    @Test
    void fewGeometries() {
        scene.geometries.add(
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
                        .setMaterial(new Material().setKD(0.3).setKS(0.4).setShininess(150)));

        scene.setLights(List.of(
                new SpotLight(new Color(700, 300, 0), new Point(-200, -200, 400), new Vector(1, 0.8, -1))
                        .setKl(0.0003).setKq(0.0000005),

                new SpotLight(new Color(0, 400, 800), new Point(200, 100, 300), new Vector(-1, -0.5, -1))
                        .setKl(0.0003).setKq(0.0000005),

                new SpotLight(new Color(300, 400, 0), new Point(100, 100, 300), new Vector(0.2, 0.5, -1))
                        .setKl(0.0003).setKq(0.0000005),

                new PointLight(new Color(200, 50, 100), new Point(-50, 0, 500))
                        .setKl(0.0004).setKq(0.0000006)
        ));

        scene.setAmbientLight(new AmbientLight(new Color(0, 0, 50)));

        cameraBuilder
                .setLocation(new Point(0, 120, 1000))
                .setDirection(Point.ZERO)
                .setVpDistance(400).setVpSize(250, 250)
                .setResolution(600, 600)
                .setMultithreading(-1)
                .setDebugPrint(0)
                .build()
                .renderImage()
                .writeToImage("fewGeometries");
    }

    /**
     * A complex scene with a variety of geometries and lights
     */
    private final Camera origenCamera = Camera.getBuilder()
            .setLocation(new Point(0, 150, 1000))
            .setDirection(new Point(0, 0, -100), new Vector(0, 1, 0))
            .setVpDistance(1000)
            .setVpSize(400, 400)
            .setResolution(1200, 1200)
            .setMultithreading(-1)
            .setDebugPrint(0)
            .setRayTracer(new Scene("Enhanced Complex Scene")
                            .setBackground(new Color(20, 20, 40))

                            .setGeometries(new Geometries(
                                    new Sphere(new Point(-150, -120, -170), 50)
                                            .setEmission(Color.BLACK)
                                            .setMaterial(new Material().setKD(0.05).setKS(0.9).setShininess(300).setKR(1.0)),

                                    new Sphere(new Point(50, -40, -100), 50)
                                            .setEmission(new Color(20, 20, 180))
                                            .setMaterial(new Material().setKD(0.4).setKS(0.8).setShininess(300)
                                                    .setKR(0.2).setKT(0.1)),

                                    new Sphere(new Point(-70, 50, -80), 20)
                                            .setEmission(new Color(220, 220, 20))
                                            .setMaterial(new Material()
                                                    .setKD(0.1).setKS(0.9).setShininess(300)
                                                    .setKT(0.85).setKR(0.15)),

                                    new Triangle(new Point(100, 0, -150), new Point(150, 50, -150), new Point(100, 100, -150))
                                            .setEmission(new Color(200, 30, 30)) // Vibrant red
                                            .setMaterial(new Material().setKD(0.3).setKS(0.9).setShininess(200).setKR(0.4)),

                                    new Triangle(new Point(-150, -50, -130), new Point(-100, 0, -130), new Point(-150, 50, -130))
                                            .setEmission(new Color(10, 180, 180))
                                            .setMaterial(new Material()
                                                    .setKD(0.2).setKS(0.6).setShininess(100)
                                                    .setKR(0.7)),

                                    new Plane(new Point(0, 0, -200), new Vector(0, 0, 1))
                                            .setEmission(new Color(60, 60, 60))
                                            .setMaterial(new Material().setKD(0.2).setKS(0.1).setShininess(5).setKR(0.4)),

                                    new Plane(new Point(0, -150, -100), new Vector(0, 1, 0))
                                            .setEmission(new Color(30, 30, 30))
                                            .setMaterial(new Material()
                                                    .setKD(0.1).setKS(0.2).setShininess(5)
                                                    .setKR(0.6).setKT(0.1)),

                                    new Polygon(new Point(-100, -100, -150), new Point(-50, -100, -150),
                                            new Point(-50, -50, -150), new Point(-100, -50, -150))
                                            .setEmission(new Color(30, 160, 30)) // More vibrant green
                                            .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(100).setKR(0.2)),

                                    new Polygon(new Point(50, 50, -140), new Point(100, 50, -140),
                                            new Point(100, 100, -140), new Point(50, 100, -140))
                                            .setEmission(new Color(180, 20, 180))
                                            .setMaterial(new Material()
                                                    .setKD(0.1).setKS(0.8).setShininess(200)
                                                    .setKT(0.7).setKR(0.3)),

                                    new Polygon(new Point(-180, -140, -100), new Point(-160, -140, -100),
                                            new Point(-160, -120, -100), new Point(-180, -120, -100))
                                            .setEmission(new Color(139, 69, 19)) // חום כהה
                                            .setMaterial(new Material()
                                                    .setKD(0.6).setKS(0.2).setShininess(10)),

                                    new Cylinder(120, 20, new Ray(new Point(-150, 50, -150), new Vector(0, 1, 1)))
                                            .setEmission(new Color(220, 120, 20))
                                            .setMaterial(new Material().setKD(0.05).setKS(0.1).setShininess(300).setKR(1.0)),

                                    //Red tube
                                    new Tube(20, new Ray(new Point(200, 0, -80), new Vector(1, 1, 0)))
                                            .setEmission(new Color(255, 0, 0))
                                            .setMaterial(new Material().setKD(0.2).setKS(0.8).setShininess(200)
                                                    .setKR(0.5).setKT(0.0)),
                                    //blue tube
                                    new Tube(15, new Ray(new Point(0, 200, -100), new Vector(1, 0, 0)))
                                            .setEmission(new Color(0, 0, 120))
                                            .setMaterial(new Material()
                                                    .setKD(0.1).setKS(0.9).setShininess(250)
                                                    .setKR(0.8).setKT(0.0))))

                            .setAmbientLight(new AmbientLight(new Color(30, 30, 30)))

                            .setLights(List.of(
                                    new PointLight(new Color(300, 180, 180), new Point(60, 50, 0))
                                            .setKl(0.00025).setKq(0.000025),

                                    new SpotLight(new Color(400, 400, 400), new Point(0, 0, 500), new Vector(0, 0, -1))
                                            .setKl(0.0001).setKq(0.000005),

                                    new SpotLight(new Color(120, 120, 400), new Point(-200, 200, 300), new Vector(1, -1, -1))
                                            .setKl(0.0001).setKq(0.000005)
                                            .setNarrowBeam(20),

                                    new DirectionalLight(new Color(150, 130, 100), new Vector(-0.5, -0.7, -0.5))
                            ))

                    , RayTracerType.SIMPLE)
            .build();

    /**
     * Produce a picture of a complex scene with all geometries and lights
     */
    @Test
    void testComplexSceneOrigen() {
        Camera camera = origenCamera;
        camera.renderImage();
        camera.writeToImage("complexSceneOrigen");
    }

    /**
     * Produce a picture of the original complex scene with a moved camera
     */
    @Test
    void testComplexSceneMoved() {
        Camera movedCamera = Camera.getBuilder(origenCamera)
                .moveCamera(new Vector(-300, 300, 100))
                .setDirection(new Point(-3, 5, -130))
                .build();

        movedCamera.renderImage();
        movedCamera.writeToImage("complexSceneMoved");

    }

    /**
     * Produce a picture of the original complex scene with a rotated camera 270 degrees
     */
    @Test
    void testComplexSceneRotated45() {
        Camera rotatedCamera = Camera.getBuilder(origenCamera)
                .rotateCamera(45)
                .build();

        rotatedCamera.renderImage();
        rotatedCamera.writeToImage("complexSceneRotated45");
    }

    /**
     * Produce a picture of the original complex scene with a rotated camera 90 degrees
     */
    @Test
    void testComplexSceneRotated90() {
        Camera rotatedCamera = Camera.getBuilder(origenCamera)
                .rotateCamera(90)
                .build();

        rotatedCamera.renderImage();
        rotatedCamera.writeToImage("complexSceneRotated90");
    }

    /**
     * Produce a picture of the original complex scene with a rotated camera 180 degrees
     */
    @Test
    void testComplexSceneRotated180() {
        Camera rotatedCamera = Camera.getBuilder(origenCamera)
                .rotateCamera(180)
                .build();

        rotatedCamera.renderImage();
        rotatedCamera.writeToImage("complexSceneRotated180");
    }

    /**
     * Produce a picture of the original complex scene with a rotated camera 270 degrees
     */
    @Test
    void testComplexSceneRotated270() {
        Camera rotatedCamera = Camera.getBuilder(origenCamera)
                .rotateCamera(270)
                .build();

        rotatedCamera.renderImage();
        rotatedCamera.writeToImage("complexSceneRotated270");
    }

}