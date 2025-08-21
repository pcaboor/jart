package geometrical_shapes;

import color.Color;
import image.Image;

public class Circle implements Drawable {

    public int radius;
    public Point centerPoint = new Point();
    public Color color = new Color();

    public Circle(int radius, Point centerPoint, Color color) {
        this.radius = radius;
        this.centerPoint = centerPoint;
        this.color = color;
    }

    @Override
    public void draw(Displayable displayable) {
        int cx = centerPoint.x;
        int cy = centerPoint.y;
        // dx=x−cx,dy=y−cy
        // racine carré distance=dx2+dy2

        for (int x = cx - radius; x <= cx + radius; x++) {
            for (int y = cy - radius; y <= cy + radius; y++) {
                if (x >= 0 && x < ((Image) displayable).getWidth()
                        && y >= 0 && y < ((Image) displayable).getHeight()) {

                    int dx = x - cx;
                    int dy = y - cy;
                    double distance = Math.sqrt(dx * dx + dy * dy);

                    // dessiner seulement le contour
                    if (Math.abs(distance - radius) < 1.0) {
                        displayable.display(x, y, this.color);
                    }
                }
            }
        }
    }

    @Override
    public Color getColor() {
        return this.color;
    }

    public static Circle random(int maxWidth, int maxHeight) {
        int radius = (int) (Math.random() * 200) + 20;
        int x = (int) (Math.random() * maxWidth);
        int y = (int) (Math.random() * maxHeight);

        Point center = new Point(x, y);
        int randomColor = (int) (Math.random() * 0xFFFFFF);
        Color color = new Color(randomColor);

        return new Circle(radius, center, color);
    }
}
