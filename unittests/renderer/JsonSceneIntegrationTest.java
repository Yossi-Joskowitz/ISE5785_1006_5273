package renderer;

import org.junit.jupiter.api.Test;
import primitives.Point;
import scene.JsonScene;
import scene.Scene;

/**
 * Integration test for rendering a scene from a JSON file.
 */
public class JsonSceneIntegrationTest {

    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    public JsonSceneIntegrationTest() {
    }

    /**
     * Renders a scene defined in a JSON file and saves the output image.
     */
    @Test
    void renderSceneFromJson() {

        Scene scene = JsonScene.importScene("src/JsonScenes/few_geometries_scene.json");

        Camera camera = Camera.getBuilder()
                .setRayTracer(scene, RayTracerType.GRID)
                .setLocation(new Point(0, 120, 1000))
                .setDirection(Point.ZERO)
                .setVpDistance(400)
                .setVpSize(250, 250)
                .setResolution(600, 600)
                .setMultithreading(-1)
                .setDebugPrint(0.5)
                .build();

        camera
                .renderImage()
                .writeToImage("renderFromJsonScene");
    }
}
