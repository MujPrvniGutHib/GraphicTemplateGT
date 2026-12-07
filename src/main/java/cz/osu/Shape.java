package cz.osu;

import java.util.ArrayList;

public class Shape {

    public ArrayList<Point2D> points;
    public Shape(){
        points = new ArrayList<>();
    }

    public void draw(V_RAM vram, int color){
        for (int i = 0; i < points.size() - 1; i++){
            Point2D start = points.get(i-1);
            Point2D end = points.get(i);
        }
    }
}
