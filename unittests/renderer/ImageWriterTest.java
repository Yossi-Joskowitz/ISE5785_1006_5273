package renderer;

import org.junit.jupiter.api.Test;
import primitives.Color;

/**
 * Unit tests for the {@link ImageWriter} class.
 */
class ImageWriterTest {

    /**
     * Empty explicit default constructor to make javadoc generator happy
     */
    ImageWriterTest() {
    }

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

        int pixWidth = 801;
        int pixHeight = 501;

        int cellsX = 16;
        int cellsY = 10;

        Color backgroundColor = new Color(0, 100, 255);
        Color gridColor = new Color(255, 165, 0);
        ImageWriter imageWriter = new ImageWriter(pixWidth, pixHeight);

        int cellWidth = pixWidth / cellsX;
        int cellHeight = pixHeight / cellsY;

        for (int y = 0; y < pixHeight; y++) {
            for (int x = 0; x < pixWidth; x++) {
                imageWriter.writePixel(x, y,
                        x % cellWidth == 0 || y % cellHeight == 0 ? gridColor : backgroundColor);
            }
        }

        imageWriter.writeToImage("grid_test");
    }
}