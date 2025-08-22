package geometrical_shapes;

import color.Color;

public class Square implements Drawable {

    public Point topLeft;
    public Point bottomRight;
    public Color color;

    // Constructeur principal : coin supérieur gauche + côté + couleur
    public Square(Point topLeft, int sideLength, Color color) {
        this.topLeft = topLeft;
        this.bottomRight = new Point(topLeft.x + sideLength, topLeft.y + sideLength, color);
        this.color = color;
    }

    // Constructeur avec couleur par défaut
    public Square(Point topLeft, int sideLength) {
        this(topLeft, sideLength, new Color());
    }

    @Override
    public void draw(Displayable displayable) {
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

    // Méthode pour créer un carré aléatoire
    public static Square random(int maxWidth, int maxHeight) {
        int side = (int) (Math.random() * 100) + 20; // côté aléatoire
        int x1 = (int) (Math.random() * (maxWidth - side));
        int y1 = (int) (Math.random() * (maxHeight - side));

        Point topLeft = new Point(x1, y1, new Color());
        return new Square(topLeft, side, new Color(0x0000FF));
    }
}
