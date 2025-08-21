package geometrical_shapes;

import color.Color;

public class Rectangle implements Drawable {

    public Point x = new Point();
    public Point y = new Point();
    public Color color = new Color();

    public Rectangle(Point x, Point y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public Rectangle(Point x, Point y) {
        this.x = x;
        this.y = y;
        this.color = new Color();
    }

    @Override
    public void draw(Displayable displayable) {
        Point topLeft = x;
        Point bottomRight = y;
        Point topRight = new Point(bottomRight.x, topLeft.y, this.color);
        Point bottomLeft = new Point(topLeft.x, bottomRight.y, this.color);

        Line l1 = new Line(topLeft, topRight, this.color);
        Line l2 = new Line(topRight, bottomRight, this.color);
        Line l3 = new Line(bottomRight, bottomLeft, this.color);
        Line l4 = new Line(bottomLeft, topLeft, this.color);

        l1.draw(displayable);
        l2.draw(displayable);
        l3.draw(displayable);
        l4.draw(displayable);
    }

    @Override
    public Color getColor() {
        return this.color;
    }

    public static Rectangle random(int maxWidth, int maxHeight) {
        // S'arrurer d'avoir un rectangle avec extrémités de la meme taille
        int width = (int) (Math.random() * 100) + 20;
        int height = (int) (Math.random() * 100) + 20;

        int x1 = (int) (Math.random() * (maxWidth - width));
        int y1 = (int) (Math.random() * (maxHeight - height));

        Point topLeft = new Point(x1, y1, new Color());
        Point bottomRight = new Point(x1 + width, y1 + height, new Color());

        return new Rectangle(topLeft, bottomRight, new Color());
    }

}
