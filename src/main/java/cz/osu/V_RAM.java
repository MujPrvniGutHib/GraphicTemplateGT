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

    public int getPixel(int x, int y) {

        return rawData[y][x];
    }

    public void setPixel(int x, int y, int red, int green, int blue) {
        // << 16 bytu. Posun o 2 mÃsta. RGB
        rawData[y][x] = 255 << 24 | ((red & 0xFF) << 16) | ((green & 0xFF) << 8) | (blue & 0xFF);
    }

    public void setPixel(int x, int y, int argb){
        rawData[y][x] = argb;
    }

    public BufferedImage getImage() {

        int[] rgbArray = new int[width * height];
        int counter = 0;
        int value;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                rgbArray[counter++] = rawData[y][x];
            }
        }

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        image.setRGB(0, 0, width, height, rgbArray, 0, width);

        return image;
    }

    public void clear(int xMin, int xMax, int yMin, int yMax, int red, int green, int blue) {

        for (int x = xMin; x <= xMax; x++) {
            for (int y = yMin; y <= yMax; y++) {

                setPixel(x, y, 200, 160, 120);

            }


        }
    }

    public static V_RAM createFrom(BufferedImage sampleImage) {

        V_RAM export = new V_RAM(sampleImage.getWidth(), sampleImage.getHeight());

        for (int row = 0; row < export.height; row++) {
            for (int col = 0; col < export.width; col++) {
                export.rawData[row][col] = sampleImage.getRGB(col, row);
            }
        }
        return export;
    }

    public Color getColor(int x, int y) {
        return new Color(rawData[y][x]);

    }
}