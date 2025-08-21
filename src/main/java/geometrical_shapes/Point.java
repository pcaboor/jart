package geometrical_shapes;

import color.Color;

public class Point implements Drawable {

    public int x;
    public int y;
    public Color color;

    // Plusieurs manières de surcharger la création de l'object
    public Point() {
        this.x = 0;
        this.y = 0;
        this.color = new Color();
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
        this.color = new Color();
    }

    public Point(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    @Override
    public void draw(Displayable displayable) {
        displayable.display(x, y, this.color);
    }

    @Override
    public Color getColor() {
        return this.color;
    }
}
