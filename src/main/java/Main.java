
import color.Color;
import geometrical_shapes.*;
import image.Image;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    public static void main(String[] args) {
        Image image = new Image(1000, 1000);
        Rectangle rectangle = new Rectangle(new Point(50, 50), new Point(300, 200));
        Pentagone pentagone = new Pentagone(new Point(300, 300), 120, new Color(0xFFA500));
        pentagone.draw(image);
        Square square = Square.random(image.getWidth(), image.getHeight());
        square.draw(image);
        rectangle.draw(image);
        Triangle triangle = new Triangle(new Point(100, 100), new Point(900, 900), new Point(100, 900));
        triangle.draw(image);
        for (int i = 0; i < 10; i++) {
            Line line = Line.random(image.getWidth(), image.getHeight());
            line.draw(image);
        }

        int min = 10;
        int max = 50;

        // Tirage aléatoire du nombre de cercles
        int nbCercles = ThreadLocalRandom.current().nextInt(min, max + 1);

        for (int i = 0; i < nbCercles; i++) {
            Circle circle = Circle.random(image.getWidth(), image.getHeight());
            circle.draw(image);
        }

        int sideLength = square.bottomRight.x - square.topLeft.x;
        int offset = sideLength / 2;

        Color cubeColor = new Color();
        cubeColor.setColor(cubeColor.blue);

        Square back = new Square(
                new Point(square.topLeft.x + offset, square.topLeft.y - offset),
                sideLength,
                cubeColor
        );

        Cube cube = new Cube(square, back, square.color);
        cube.draw(image);

        image.save("image.png");
    }
}
