package cz.osu;

import java.awt.*;



public class Point2D {
    public double X;
    public double Y;
    public Point2D (double x, double y){
        this.X = x;
        this.Y = y;
    }
    public Point getIntPoint(){
        return new Point((int)Math.round(X), (int)Math.round(Y));
    }
}
