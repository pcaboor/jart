package geometrical_shapes;

import color.Color;

public class Cube implements Drawable {

    public Square a;
    public Square b;
    public Color color;

    // Constructeur principal : coin supérieur gauche + côté + couleur
    public Cube(Square a, Square b, Color color) {
        this.a = a;
        this.b = b;
        this.color = color;
    }

    @Override
    public void draw(Displayable displayable) {

        a.draw(displayable);
        b.draw(displayable);

        // Calculer les autres coins des carrés
        Point aTopRight = new Point(a.bottomRight.x, a.topLeft.y, a.color);
        Point aBottomLeft = new Point(a.topLeft.x, a.bottomRight.y, a.color);
        
        Point bTopRight = new Point(b.bottomRight.x, b.topLeft.y, b.color);
        Point bBottomLeft = new Point(b.topLeft.x, b.bottomRight.y, b.color);

        Point[] front = {a.topLeft, aTopRight, a.bottomRight, aBottomLeft};
        Point[] back = {b.topLeft, bTopRight, b.bottomRight, bBottomLeft};

        for (int i = 0; i < 4; i++) {
            new Line(front[i], back[i], color).draw(displayable);
        }

    }

    @Override
    public Color getColor() {
        return this.color;
    }

}
