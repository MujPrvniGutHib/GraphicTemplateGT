package cz.osu;

import java.awt.*;
import java.util.ArrayList;


public class Shape {

    public ArrayList<Point2D> points;
    public Shape(){
        points = new ArrayList<>();
    }

    public void translate(double dx, double dy){
        for (Point2D p : points){
            p.X += dx;
            p.Y += dy;
        }
    }
    public void scale(double sx, double sy){
        for (Point2D p : points){
            p.X *= sx;
            p.Y *= sy;
        }
    }
    public void rotate(double angle){
        double rad = Math.toRadians(angle);
        double cos = Math.cos(rad);
        double sin = Math.sin(rad);

        for (Point2D p : points){
            double xNew = p.X * cos - p.Y * sin;
            double yNew = p.X * sin + p.Y * cos;
            p.X = xNew;
            p.Y = yNew;
        }
    }

    public void draw(V_RAM vram, Color color){
        Point start = points.getLast().getIntPoint();


        for (int i = 0; i < points.size() - 1; i++){

            Point end = points.get(i).getIntPoint();

            lineDrawing.drawLine(start, end, color, vram);

        }
    }


}
