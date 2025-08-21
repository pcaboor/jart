package geometrical_shapes;

import color.Color;

public class Line implements Drawable {

    public Point x = new Point();
    public Point y = new Point();
    public Color color = new Color();

    public Line(Point x, Point y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    @Override
    public void draw(Displayable displayable) {

        // 1. Récupération des coordonnées :
        // int x1 = x.x, y1 = x.y;  // Point de départ
        // int x2 = y.x, y2 = y.y;  // Point d'arrivée
        // 2. Calcul des distances :
        // int dx = Math.abs(x2 - x1);  // Distance horizontale
        // int dy = Math.abs(y2 - y1);  // Distance verticale
        // 3. Direction du tracé :
        // int sx = x1 < x2 ? 1 : -1;  // Direction X (1 = droite, -1 = gauche)
        // int sy = y1 < y2 ? 1 : -1;  // Direction Y (1 = bas, -1 = haut)
        // 4. Erreur initiale :
        // int err = dx - dy;
        // C'est le "compteur d'erreur" qui détermine quand avancer en X ou en Y.
        // 5. Boucle de tracé :
        // - On dessine le pixel actuel
        // - On calcule si on doit avancer en X, en Y, ou les deux
        // - On continue jusqu'à atteindre le point final
        int x1 = x.x;
        int y1 = x.y;
        int x2 = y.x;
        int y2 = y.y;

        // Algorithme de Bresenham pour tracer une ligne
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);
        int sx = x1 < x2 ? 1 : -1;
        int sy = y1 < y2 ? 1 : -1;
        int err = dx - dy;

        int currentX = x1;
        int currentY = y1;

        while (true) {
            displayable.display(currentX, currentY, this.color);

            if (currentX == x2 && currentY == y2) {
                break;
            }
            int e2 = 2 * err;
            if (e2 > -dy) {
                err -= dy;
                currentX += sx;
            }
            if (e2 < dx) {
                err += dx;
                currentY += sy;
            }
        }
    }

    @Override
    public Color getColor() {
        return this.color;
    }

    public static Line random(int maxWidth, int maxHeight) {
        int x1 = (int) (Math.random() * maxWidth);
        int y1 = (int) (Math.random() * maxHeight);
        int x2 = (int) (Math.random() * maxWidth);
        int y2 = (int) (Math.random() * maxHeight);

        Point p1 = new Point(x1, y1);
        Point p2 = new Point(x2, y2);

        // Générer une couleur aléatoire
        int randomColor = (int) (Math.random() * 0xFFFFFF);
        Color color = new Color(randomColor);

        return new Line(p1, p2, color);
    }

}
