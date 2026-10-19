
package cz.osu;

import java.awt.*;
import java.awt.image.BufferedImage;

public class V_RAM {

    private int width;
    private int height;
    private int[][] rawData;

    public V_RAM(int width, int height) {
        this.width = width;
        this.height = height;
        rawData = new int[height][width];
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    // Returns the pixel as an RGB integer
    public int getPixel(int x, int y) {
        return rawData[x][y];
    }

    // Returns the pixel as a Color object
    public Color getColor(int x, int y) {
        return new Color(rawData[x][y], true);
    }

    // Sets a pixel using RGB values
    public void setPixel(int x, int y, int red, int green, int blue) {
        rawData[y][x] = 255 << 24
                | ((red & 0xFF) << 16)
                | ((green & 0xFF) << 8)
                | (blue & 0xFF);
    }

    // Sets a pixel using a Color object
    public void setPixel(int x, int y, Color color) {
        rawData[x][y] = color.getRGB();
    }

    public void clear(int red, int green, int blue) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                setPixel(x, y, red, green, blue);
            }
        }
    }

    public void drawBorder() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (x == 0 || x == width - 1
                        || y == 0 || y == height - 1) {
                    setPixel(x, y, 0, 0, 255);
                }
            }
        }
    }

    public static V_RAM createFrom(BufferedImage sampleImage) {
        V_RAM export = new V_RAM(
                sampleImage.getWidth(),
                sampleImage.getHeight()
        );

        for (int y = 0; y < export.height; y++) {
            for (int x = 0; x < export.width; x++) {
                export.rawData[y][x] = sampleImage.getRGB(x, y);
            }
        }

        return export;
    }

    public BufferedImage getImage() {
        int[] rgbArray = new int[width * height];
        int counter = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                rgbArray[counter++] = rawData[y][x];
            }
        }

        BufferedImage image = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_RGB
        );

        image.setRGB(0, 0, width, height, rgbArray, 0, width);

        return image;
    }
}
