package geometrical_shapes;

import color.Color;

public class Pentagone implements Drawable {

    public Point a, b, c, d, e;
    public Color color;

    // Constructeur : centre + rayon
    public Pentagone(Point center, int radius, Color color) {
        this.color = color;

        // 5 sommets espacés de 72° (360 / 5)
        this.a = computeVertex(center, radius, 90);
        this.b = computeVertex(center, radius, 162);
        this.c = computeVertex(center, radius, 234);
        this.d = computeVertex(center, radius, 306);
        this.e = computeVertex(center, radius, 18);
    }

    // Méthode utilitaire pour calculer un sommet
    private Point computeVertex(Point center, int radius, double angleDegrees) {
        double angle = Math.toRadians(angleDegrees);
        int x = (int) (center.x + radius * Math.cos(angle));
        int y = (int) (center.y - radius * Math.sin(angle));
        return new Point(x, y, this.color);
    }

    @Override
    public void draw(Displayable displayable) {
        Line l1 = new Line(a, b, this.color);
        Line l2 = new Line(b, c, this.color);
        Line l3 = new Line(c, d, this.color);
        Line l4 = new Line(d, e, this.color);
        Line l5 = new Line(e, a, this.color);

        l1.draw(displayable);
        l2.draw(displayable);
        l3.draw(displayable);
        l4.draw(displayable);
        l5.draw(displayable);
    }

    @Override
    public Color getColor() {
        return this.color;
    }
}
