package cz.osu;

import java.awt.*;

public class BezierCurve {


    public BezierCurve(Point2D p0, Point2D p1, Point2D p2, Point2D p3) {
        this.p0 = p0;
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    public Point2D p0;
    public Point2D p1;
    public Point2D p2;
    public Point2D p3;

    public Point2D getPoint(double t){

        double mt1 = 1 -t;
        double mt2 = mt1 * mt1;
        double mt3 = mt2 * mt1;

        double t2 = t * t;
        double t3 = t2 * t;


        double x = mt3 * p0.X +
                3 * mt2 * t * p1.X +
                3 * mt1 * t2 * p2.X +
                t3 * p3.X;

        double y = mt3 * p0.Y +
                3 * mt2 * t * p1.Y +
                3 * mt1 * t2 * p2.Y +
                t3 * p3.Y;

        return new Point2D(x, y);
    }
}