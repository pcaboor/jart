package color;

public class Color {

    public int red = 0xFF0000;
    public int blue = 0x0000FF;
    public int green = 0x00FF00;
    public int yellow = 0xFFFF00;
    public int pink = 0xFFC0CB;
    public int orange = 0xFFA500;
    public int purple = 0x800080;
    public int white = 0xFFFFFF;

    private int currentColor;

    public Color() {
        currentColor = red;
    }

    public Color(int color) {
        currentColor = color;
    }

    // renvoie la couleur au format ARGB pour BufferedImage
    public int toARGB() {
        return 0xFF000000 | currentColor;
    }

    public void setColor(int color) {
        currentColor = color;
    }
}
