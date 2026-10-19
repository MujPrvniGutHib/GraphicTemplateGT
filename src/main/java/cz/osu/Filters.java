package cz.osu;

import java.awt.*;

public class Filters {

    public static void saturate(V_RAM vram, float factor) {

        for (int x = 0; x < vram.getWidth(); x++) {
            for (int y = 0; y < vram.getHeight(); y++) {

                Color color = vram.getColor(x,y);
                float[] hsb =  Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);

                hsb[1] *= 0;
                hsb[1] = Math.min(1, Math.max(0, hsb[1]));

                int argb = Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]);

                vram.setPixel(argb, x,y);
            }
        }

    }
}
