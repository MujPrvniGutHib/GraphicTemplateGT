package cz.osu;

import java.awt.*;

public class lineDrawing {

    public static void draw(Point start, Point end, Color color, V_RAM vram){

        //implementace DDA s větvícím stromem


        //start < end
        //body jsou ve vramě
        //stoupající s mírným sklonem    y start < y end


        int dX = end.x - start.x;
        int dY = end.y - start.y;


        for (int i = 0; i <= dX; i++){
            //kde jeo normovaná box v x souřadnici
            double t = 1.0 * i / dX;
            double y = start.y * (1 - t) + end.y * t;

            int yInt = (int)Math.round(y);

            vram.setPixel(color.getRGB(), start.x + i, yInt);
        }
    }
}
