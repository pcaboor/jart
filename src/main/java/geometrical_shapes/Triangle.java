package geometrical_shapes;

import color.Color;

public class Triangle implements Drawable {

    public Point x = new Point();
    public Point y = new Point();
    public Point z = new Point();
    public Color color = new Color();

    public Triangle(Point x, Point y, Point z, Color color) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.color = color;
    }

    public Triangle(Point x, Point y, Point z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.color = new Color();
    }

    @Override
    public void draw(Displayable displayable) {
        Line l1 = new Line(x, y, this.color);
        Line l2 = new Line(y, z, this.color);
        Line l3 = new Line(x, z, this.color);

        l1.draw(displayable);
        l2.draw(displayable);
        l3.draw(displayable);
    }

    @Override
    public Color getColor() {
        return this.color;
    }

    public static Triangle random(int maxWidth, int maxHeight) {
        int x1 = (int) (Math.random() * maxWidth);
        int y1 = (int) (Math.random() * maxHeight);
        int x2 = (int) (Math.random() * maxWidth);
        int y2 = (int) (Math.random() * maxHeight);
        int x3 = (int) (Math.random() * maxWidth);
        int y3 = (int) (Math.random() * maxHeight);

        Point p1 = new Point(x1, y1, new Color());
        Point p2 = new Point(x2, y2, new Color());
        Point p3 = new Point(x3, y3, new Color());

        return new Triangle(p1, p2, p3, new Color());
    }
}
