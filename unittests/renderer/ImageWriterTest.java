package renderer;

import org.junit.jupiter.api.Test;
import primitives.Color;

/**
 * Unit tests for the {@link ImageWriter} class.
 */
class ImageWriterTest {

    /**
     * Test method for {@link renderer.ImageWriter#ImageWriter(int, int)}.
     */
    @Test
    void testWriteToImage() {

    }

    /**
     * Test method for {@link renderer.ImageWriter#writePixel(int, int, primitives.Color)}.
     */
    @Test
    void testWritePixel() {


        int pixWidth = 800;
        int pixHeight = 500;

        int cellsX = 16;
        int cellsY = 10;

        Color backgroundColor = new Color(0, 100, 255);

        ImageWriter imageWriter = new ImageWriter(pixWidth, pixHeight);

        int cellWidth = pixWidth / cellsX;
        int cellHeight = pixHeight / cellsY;

        for (int y = 0; y < pixHeight; y++) {
            for (int x = 0; x < pixWidth; x++) {
                if (x % cellWidth == 0 || y % cellHeight == 0) {
                    imageWriter.writePixel(x, y, Color.BLACK);
                } else {
                    imageWriter.writePixel(x, y, backgroundColor);
                }
            }
        }

        imageWriter.writeToImage("grid_test");
    }
}