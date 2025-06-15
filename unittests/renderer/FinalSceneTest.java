package renderer;

import org.junit.jupiter.api.Test;
import primitives.Point;
import scene.JsonScene;
import scene.Scene;

/**
 * Integration test for rendering a scene from a JSON file.
 */
public class FinalSceneTest {

    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    public FinalSceneTest() {
    }

    /**
     * A scene for the tests, imported from a JSON file.
     */
    private final Scene scene = JsonScene.importScene("src/JsonScenes/final_scene.json");

    /**
     * Camera for rendering the scene.
     */
    private final Camera camera = Camera.getBuilder()
            .setLocation(new Point(0, 120, 1000))
            .setDirection(Point.ZERO)
            .setVpDistance(400)
            .setVpSize(250, 250)
            .setResolution(600, 600)
            .setDebugPrint(0.01)
            .build();

    /**
     * Renders the final scene using multithreading with a grid ray tracer.
     */
    @Test
    void renderGridSceneWhitMT() {
        Camera gridCamera = Camera.getBuilder(camera)
                .setMultithreading(-1)
                .setRayTracer(scene, RayTracerType.GRID)
                .build();

        gridCamera
                .renderImage()
                .writeToImage("final_scene_GRID_MT_rendered");
    }

    /**
     * Renders the final scene using multithreading with a simple ray tracer.
     */
    @Test
    void renderSimpleSceneWhitMT() {
        Camera simpleCamera = Camera.getBuilder(camera)
                .setMultithreading(-1)
                .setRayTracer(scene, RayTracerType.SIMPLE)
                .build();

        simpleCamera
                .renderImage()
                .writeToImage("final_scene_SIMPLE_MT_rendered");
    }

    /**
     * Renders the final scene using a grid ray tracer.
     */
    @Test
    void renderGridScene() {
        Camera gridCamera = Camera.getBuilder(camera)
                .setRayTracer(scene, RayTracerType.GRID)
                .build();

        gridCamera
                .renderImage()
                .writeToImage("final_scene_GRID_rendered");
    }

    /**
     * Renders the final scene using a simple ray tracer.
     */
    @Test
    void renderSimpleScene() {
        Camera simpleCamera = Camera.getBuilder(camera)
                .setRayTracer(scene, RayTracerType.SIMPLE)
                .build();

        simpleCamera
                .renderImage()
                .writeToImage("final_scene_SIMPLE_rendered");
    }

}
