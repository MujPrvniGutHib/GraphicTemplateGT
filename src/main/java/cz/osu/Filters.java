package cz.osu;

import java.awt.Color;

public class Filters {
    public static void grayscale(V_RAM vram){
        for (int y = 0; y < vram.getHeight(); y++){
            for (int x = 0; x < vram.getWidth(); x++){

                Color color = vram.getPixelColor(x, y);

                int l = (int)Math.round((color.getRed() + color.getGreen() + color.getBlue()) / 3.0);

                l = Math.min(255, Math.max(0,l));

                vram.setPixel(x, y, (int) l, (int) l, (int) l);
            }
        }
    }

    public static void saturation(V_RAM vram){
        for (int y = 0; y < vram.getHeight(); y++){
            for (int x = 0; x < vram.getWidth(); x++) {
                Color color = vram.getPixelColor(x, y);

                float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);

                hsb[1] = Math.max(0.0f, Math.min(1.0f, hsb[1] * 1.5f));

                int rgb = Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]);

                vram.setPixel(x, y, new Color(rgb));
            }
        }
    }

    public static void removeGreen(V_RAM vram){
        for (int y = 0; y < vram.getHeight(); y++){
            for (int x = 0; x < vram.getWidth(); x++) {
                Color color = vram.getPixelColor(x, y);

                float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);

                if (hsb[0] >= 0.20f && hsb[0] <= 0.45f && hsb[1] >= 0.15f) {
                    hsb[1] = 0.0f;
                    int rgb = Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]);
                    vram.setPixel(x, y, new Color(rgb));
                }
            }
        }
    }

    public static void blur(V_RAM vram){
        V_RAM copy = vram.copy();

        // 3x3 obsahuje samé jedničky
        float[][] kernel = new float[3][3];

        kernel[0][0] = 1;
        kernel[0][1] = 1;
        kernel[0][2] = 1;
        kernel[1][0] = 1;
        kernel[1][1] = 1;
        kernel[1][2] = 1;
        kernel[2][0] = 1;
        kernel[2][1] = 1;
        kernel[2][2] = 1;

        for (int y = 1; y < vram.getHeight() - 1; y++){
            for (int x = 1; x < vram.getWidth() - 1; x++){

                float r = 0;
                float g = 0;
                float b = 0;

                for (int yK = 0; yK < 3; yK++){
                    for (int xK = 0; xK < 3; xK++){

                        Color color = copy.getPixelColor(x + xK - 1, y + yK - 1);

                        r += color.getRed() * kernel[yK][xK];
                        g += color.getGreen() * kernel[yK][xK];
                        b += color.getBlue() * kernel[yK][xK];
                    }
                }

                r = r / 9;
                g = g / 9;
                b = b / 9;

                vram.setPixel(x, y, (int) r, (int) g, (int) b);
            }
        }
    }

    public static void edgeDetect(V_RAM vram){
        V_RAM copy = vram.copy();

        // 3x3 detekce hran (Laplaceův operátor)
        float[][] kernel = new float[3][3];

        kernel[0][0] = -1;
        kernel[0][1] = -1;
        kernel[0][2] = -1;
        kernel[1][0] = -1;
        kernel[1][1] = 8;
        kernel[1][2] = -1;
        kernel[2][0] = -1;
        kernel[2][1] = -1;
        kernel[2][2] = -1;

        for (int y = 1; y < vram.getHeight() - 1; y++){
            for (int x = 1; x < vram.getWidth() - 1; x++){

                float r = 0;
                float g = 0;
                float b = 0;

                for (int yK = 0; yK < 3; yK++){
                    for (int xK = 0; xK < 3; xK++){

                        Color color = copy.getPixelColor(x + xK - 1, y + yK - 1);

                        r += color.getRed() * kernel[yK][xK];
                        g += color.getGreen() * kernel[yK][xK];
                        b += color.getBlue() * kernel[yK][xK];
                    }
                }

                r = Math.min(255, Math.max(0, r));
                g = Math.min(255, Math.max(0, g));
                b = Math.min(255, Math.max(0, b));

                vram.setPixel(x, y, (int) r, (int) g, (int) b);
            }
        }
    }


    public static V_RAM resize(V_RAM vram, double ratio) {
        // Kontrola platného poměru
        if (!Double.isFinite(ratio) || ratio <= 0) {
            return vram;
        }

        // Výpočet nových rozměrů v procentech
        double newWidth = vram.getWidth() * (ratio / 100.0);
        double newHeight = vram.getHeight() * (ratio / 100.0);

        // Ochrana před příliš velkým nebo malým obrázkem
        if (newWidth > 1200 || newHeight > 1200 ||
                newWidth < 1 || newHeight < 1) {
            return vram;
        }

        V_RAM export = new V_RAM((int) newWidth, (int) newHeight);

        for (int y = 0; y < export.getHeight(); y++) {
            for (int x = 0; x < export.getWidth(); x++) {

                // Normované souřadnice
                double nX = 1.0 * x / export.getWidth();
                double nY = 1.0 * y / export.getHeight();

                // Souřadnice původního obrázku
                int sX = (int) (nX * vram.getWidth());
                int sY = (int) (nY * vram.getHeight());

                // Nejbližší soused
                export.setPixel(x, y, vram.getPixelColor(sX, sY));
            }
        }

        return export;
    }
}
