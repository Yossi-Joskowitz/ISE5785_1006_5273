package renderer;

import geometries.*;
import lighting.*;
import org.junit.jupiter.api.Test;
import primitives.*;
import scene.Scene;

/**
 * Test class for comparing hard and soft shadows in a 3D scene.
 */
public class ShadowComparisonTest {

    /**
     * Number of samples in each row for soft shadows.
     */
    private static final int SAMPLES_IN_ROW = 5;

    /**
     * Radius for basic light sources in the scene.
     */
    private static final double RADIUS_BASIC = 2;

    /**
     * Default constructor to satisfy JavaDoc generator.
     */
    public ShadowComparisonTest() { /* to satisfy JavaDoc generator */ }

    /**
     * The scene to render.
     */
    private final Scene scene = new Scene("Furnished Room");

    /**
     * The base camera configuration for the scene.
     */
    private final Camera.Builder baseCamera = Camera.getBuilder()
            .setLocation(new Point(0, 50, 180))
            .setDirection(new Vector(0, -0.1, -1), new Vector(0, 1, -0.1))
            .setVpDistance(100)
            .setVpSize(75, 60)
            .setMultithreading(-1)
            .setDebugPrint(1)
            .setRayTracer(scene, RayTracerType.SIMPLE);

    /**
     * Adds a floor to the scene.
     */
    private void addFloor() {
        scene.geometries.add(new Plane(new Point(0, 0, 0), new Vector(0, 1, 0))
                .setMaterial(new Material().setKD(0.6))
                .setEmission(new Color(139, 69, 19)));
    }

    /**
     * Creates a box geometry defined by two points, an emission color, and a material.
     *
     * @param p1       One corner of the box.
     * @param p2       The opposite corner of the box.
     * @param emission The color to emit from the box.
     * @param material The material properties of the box.
     * @return A Geometries object containing the box polygons.
     */
    private Geometries createBox(Point p1, Point p2, Color emission, Material material) {
        Geometries box = new Geometries();

        double x1 = Math.min(p1.getX(), p2.getX()), x2 = Math.max(p1.getX(), p2.getX());
        double y1 = Math.min(p1.getY(), p2.getY()), y2 = Math.max(p1.getY(), p2.getY());
        double z1 = Math.min(p1.getZ(), p2.getZ()), z2 = Math.max(p1.getZ(), p2.getZ());

        Point A = new Point(x1, y1, z1), B = new Point(x2, y1, z1),
                C = new Point(x2, y1, z2), D = new Point(x1, y1, z2),
                E = new Point(x1, y2, z1), F = new Point(x2, y2, z1),
                G = new Point(x2, y2, z2), H = new Point(x1, y2, z2);

        box.add(
                new Polygon(A, B, C, D).setMaterial(material).setEmission(emission),
                new Polygon(E, F, G, H).setMaterial(material).setEmission(emission),
                new Polygon(A, B, F, E).setMaterial(material).setEmission(emission),
                new Polygon(B, C, G, F).setMaterial(material).setEmission(emission),
                new Polygon(C, D, H, G).setMaterial(material).setEmission(emission),
                new Polygon(D, A, E, H).setMaterial(material).setEmission(emission)
        );

        return box;
    }

    /**
     * Adds a table to the scene with a wooden top and cylindrical legs.
     */
    private void addTable() {
        Color wood = new Color(160, 82, 45);
        Material mat = new Material().setKD(0.7).setKS(0.3).setShininess(50);
        scene.geometries.add(createBox(new Point(-20, 20, -15), new Point(20, 23, 15), wood, mat));

        Point[] legs = {
                new Point(-18, 0, -13),
                new Point(18, 0, -13),
                new Point(-18, 0, 13),
                new Point(18, 0, 13)
        };

        for (Point pos : legs) {
            scene.geometries.add(new Cylinder(23, 1, new Ray(pos, new Vector(0, 1, 0)))
                    .setMaterial(mat).setEmission(wood));
        }

        scene.geometries.add(new Cylinder(
                1.5,
                1.2,
                new Ray(new Point(5, 23, 5), new Vector(0, 1, 0)))
                .setEmission(new Color(180, 100, 200))
                .setMaterial(new Material().setKD(0.4).setKS(0.6).setShininess(80))
        );

        scene.geometries.add(createBox(
                new Point(-5, 23, -6), new Point(0, 26, -1),
                new Color(50, 120, 220),
                new Material().setKD(0.3).setKS(0.6).setShininess(60))
        );

        scene.geometries.add(new Sphere(
                new Point(-8, 24.5, -5),
                1.5)
                .setEmission(new Color(200, 30, 30))
                .setMaterial(new Material().setKD(0.5).setKS(0.4).setShininess(40))
        );

    }

    /**
     * Adds a sun sphere to the scene.
     */
    private void addSunSphere() {
        double sunX = -25;
        double sunY = 100;
        double sunZ = -350;

        Color sunColor = new Color(255, 230, 150);

        scene.geometries.add(new Sphere(new Point(sunX, sunY, sunZ), 10)
                .setEmission(sunColor)
                .setMaterial(new Material().setKD(0.5).setKS(0.6).setShininess(80)));

    }

    /**
     * Adds a cabinet to the scene with hinges and a handle.
     */
    private void addCabinet() {
        Color color = new Color(101, 67, 33);
        Material mat = new Material().setKD(0.6).setKS(0.2).setShininess(40);

        Point bottomLeft = new Point(70, 0, -195);
        Point topRight = new Point(105, 70, -160);

        scene.geometries.add(createBox(bottomLeft, topRight, color, mat));

        Material metal = new Material().setKD(0.2).setKS(0.8).setShininess(100);
        Color hingeColor = new Color(70, 70, 70);

        scene.geometries.add(new Cylinder(
                1.2, 0.6, new Ray(new Point(105.2, 15, -159.9), new Vector(0, 1, 0)))
                .setMaterial(metal).setEmission(hingeColor));

        scene.geometries.add(new Cylinder(
                1.2, 0.6, new Ray(new Point(105.2, 50, -159.9), new Vector(0, 1, 0)))
                .setMaterial(metal).setEmission(hingeColor));

        scene.geometries.add(new Sphere(
                new Point(71, 35, -159.8), 1.5)
                .setMaterial(metal)
                .setEmission(new Color(100, 100, 100)));
    }

    /**
     * Adds a sofa to the scene.
     */
    private void addSofa() {
        Color color = new Color(40, 90, 130);
        Material mat = new Material().setKD(0.8).setKS(0.2).setShininess(30);

        scene.geometries.add(createBox(
                new Point(-65, 0, -75), new Point(-35, 15, -55), color, mat));

        scene.geometries.add(createBox(
                new Point(-65, 15, -80), new Point(-35, 30, -75), color.scale(0.7), mat));

    }

    /**
     * Adds a back wall with a window and glass to the scene.
     */
    private void addBackWallWithWindowAndGlass() {
        Color wallColor = new Color(200, 180, 160);
        Color frameColor = new Color(20, 20, 20);
        Color glassColor = new Color(100, 150, 255);

        Material wallMaterial = new Material().setKD(0.6).setKS(0.1).setShininess(20);
        Material frameMaterial = new Material().setKD(0.1);
        Material glassMaterial = new Material().setKD(0.1).setKS(0.7).setShininess(100).setKT(0.85);

        double wallZ = -200;
        double wallWidth = 300;
        double wallHeight = 180;
        double wallBottomY = 0;

        double windowWidth = 70;
        double windowHeight = 60;
        double windowLeft = -windowWidth / 2;
        double windowRight = windowWidth / 2;
        double windowBottom = 40;
        double windowTop = windowBottom + windowHeight;
        double frameThickness = 3;

        scene.geometries.add(new Polygon(
                new Point(-wallWidth / 2, wallBottomY, wallZ),
                new Point(windowLeft, wallBottomY, wallZ),
                new Point(windowLeft, wallBottomY + wallHeight, wallZ),
                new Point(-wallWidth / 2, wallBottomY + wallHeight, wallZ))
                .setMaterial(wallMaterial).setEmission(wallColor));

        scene.geometries.add(new Polygon(
                new Point(windowRight, wallBottomY, wallZ),
                new Point(wallWidth / 2, wallBottomY, wallZ),
                new Point(wallWidth / 2, wallBottomY + wallHeight, wallZ),
                new Point(windowRight, wallBottomY + wallHeight, wallZ))
                .setMaterial(wallMaterial).setEmission(wallColor));

        scene.geometries.add(new Polygon(
                new Point(windowLeft, wallBottomY, wallZ),
                new Point(windowRight, wallBottomY, wallZ),
                new Point(windowRight, windowBottom, wallZ),
                new Point(windowLeft, windowBottom, wallZ))
                .setMaterial(wallMaterial).setEmission(wallColor));

        scene.geometries.add(new Polygon(
                new Point(windowLeft, windowTop, wallZ),
                new Point(windowRight, windowTop, wallZ),
                new Point(windowRight, wallBottomY + wallHeight, wallZ),
                new Point(windowLeft, wallBottomY + wallHeight, wallZ))
                .setMaterial(wallMaterial).setEmission(wallColor));

        scene.geometries.add(new Polygon(
                new Point(windowLeft - frameThickness, windowBottom, wallZ + 0.02),
                new Point(windowLeft, windowBottom, wallZ + 0.02),
                new Point(windowLeft, windowTop, wallZ + 0.02),
                new Point(windowLeft - frameThickness, windowTop, wallZ + 0.02))
                .setMaterial(frameMaterial).setEmission(frameColor));

        scene.geometries.add(new Polygon(
                new Point(windowRight, windowBottom, wallZ + 0.02),
                new Point(windowRight + frameThickness, windowBottom, wallZ + 0.02),
                new Point(windowRight + frameThickness, windowTop, wallZ + 0.02),
                new Point(windowRight, windowTop, wallZ + 0.02))
                .setMaterial(frameMaterial).setEmission(frameColor));

        scene.geometries.add(new Polygon(
                new Point(windowLeft - frameThickness, windowBottom - frameThickness, wallZ + 0.02),
                new Point(windowRight + frameThickness, windowBottom - frameThickness, wallZ + 0.02),
                new Point(windowRight + frameThickness, windowBottom, wallZ + 0.02),
                new Point(windowLeft - frameThickness, windowBottom, wallZ + 0.02))
                .setMaterial(frameMaterial).setEmission(frameColor));

        scene.geometries.add(new Polygon(
                new Point(windowLeft - frameThickness, windowTop, wallZ + 0.02),
                new Point(windowRight + frameThickness, windowTop, wallZ + 0.02),
                new Point(windowRight + frameThickness, windowTop + frameThickness, wallZ + 0.02),
                new Point(windowLeft - frameThickness, windowTop + frameThickness, wallZ + 0.02))
                .setMaterial(frameMaterial).setEmission(frameColor));

        double midY = (windowBottom + windowTop) / 2;
        scene.geometries.add(new Polygon(
                new Point(windowLeft, midY - frameThickness / 2, wallZ + 0.03),
                new Point(windowRight, midY - frameThickness / 2, wallZ + 0.03),
                new Point(windowRight, midY + frameThickness / 2, wallZ + 0.03),
                new Point(windowLeft, midY + frameThickness / 2, wallZ + 0.03))
                .setMaterial(frameMaterial).setEmission(frameColor));

        double midX = (windowLeft + windowRight) / 2;
        scene.geometries.add(new Polygon(
                new Point(midX - frameThickness / 2, windowBottom, wallZ + 0.03),
                new Point(midX + frameThickness / 2, windowBottom, wallZ + 0.03),
                new Point(midX + frameThickness / 2, windowTop, wallZ + 0.03),
                new Point(midX - frameThickness / 2, windowTop, wallZ + 0.03))
                .setMaterial(frameMaterial).setEmission(frameColor));

        scene.geometries.add(new Polygon(
                new Point(windowLeft, windowBottom, wallZ + 0.01),
                new Point(windowRight, windowBottom, wallZ + 0.01),
                new Point(windowRight, windowTop, wallZ + 0.01),
                new Point(windowLeft, windowTop, wallZ + 0.01))
                .setMaterial(glassMaterial).setEmission(glassColor));
    }

    /**
     * Adds lights to the scene.
     *
     * @param soft If true, adds soft shadows; otherwise, adds hard shadows.
     */
    private void addLights(boolean soft) {
        scene.lights.clear();
        scene.setAmbientLight(new AmbientLight(new Color(20, 20, 20)));

        scene.lights.add(new SpotLight(
                new Color(1000, 900, 700),
                new Point(-100, 200, -320),
                new Vector(0.35, -0.7, 1))
                .setKl(0.0005)
                .setKq(0.00005)
                .setSizeOfLight(soft ? 3.0 * RADIUS_BASIC : 0)
                .setNumOfSamples(soft ? SAMPLES_IN_ROW * SAMPLES_IN_ROW : 1));

        scene.lights.add(new PointLight(new Color(180, 210, 255), new Point(-70, 70, 50))
                .setKl(0.0007).setKq(0.0002)
                .setSizeOfLight(soft ? 2.0 * RADIUS_BASIC : 0)
                .setNumOfSamples(soft ? SAMPLES_IN_ROW * SAMPLES_IN_ROW : 1));

        scene.lights.add(new SpotLight(new Color(255, 220, 160), new Point(0, 100, 0), new Vector(0, -1, 0.2))
                .setKl(0.0002).setKq(0.00005).setNarrowBeam(5)
                .setSizeOfLight(soft ? 1.5 * RADIUS_BASIC : 0)
                .setNumOfSamples(soft ? SAMPLES_IN_ROW * SAMPLES_IN_ROW : 1));
    }

    /**
     * Renders the scene and saves the image with the specified name.
     *
     * @param name        The name of the output image file.
     * @param softShadows If true, renders with soft shadows; otherwise, renders with hard shadows.
     */
    private void render(String name, boolean softShadows) {
        addLights(softShadows);
        baseCamera
                .setResolution(800, 600)
                .build()
                .renderImage()
                .writeToImage(name);
    }

    /**
     * Tests rendering hard shadows in the scene.
     */
    @Test
    public void testHardShadows() {
        buildScene();
        render("furniture_hard", false);
    }

    /**
     * Tests rendering soft shadows in the scene.
     */
    @Test
    public void testSoftShadows() {
        buildScene();
        render("furniture_soft", true);
    }

    /**
     * Integration test for soft shadows in a regular grid..
     */
    @Test
    public void testSoftShadowsRegularGrid() {
        buildScene();
        addLights(true);
        baseCamera
                .setResolution(800, 600)
                .setRayTracer(scene, RayTracerType.GRID)
                .build()
                .renderImage()
                .writeToImage("furniture_soft_grid");
    }

    /**
     * Builds the scene by adding various geometries and lights.
     */
    private void buildScene() {
        addFloor();
        addTable();
        addSunSphere();
        addCabinet();
        addSofa();
        addBackWallWithWindowAndGlass();
    }
}
