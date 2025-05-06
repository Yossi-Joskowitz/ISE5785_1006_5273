package renderer;

import org.junit.jupiter.api.Test;
import primitives.Color;

class ImageWriterTest {

    @Test
    void testWriteToImage() {

    }

    /**
     * Test method for {@link renderer.ImageWriter#writePixel(int, int, primitives.Color)}.
     */
    @Test
    void testWritePixel() {

        //pixels
        int width = 800;
        int height = 500;

        int cellsX = 16;
        int cellsY = 10;

        Color backgroundColor = new Color(0, 100, 255);

        ImageWriter imageWriter = new ImageWriter(width, height);

        int cellWidth = width / cellsX;
        int cellHeight = height / cellsY;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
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