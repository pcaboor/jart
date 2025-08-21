package image;

import color.Color;
import geometrical_shapes.Displayable;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Image implements Displayable {

    public int height;
    public int width;
    private BufferedImage finalImage;

    public Image() {
        this.height = 0;
        this.width = 0;
    }

    public Image(int height, int width) {
        this.height = height;
        this.width = width;
        this.finalImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public BufferedImage getMyImage() {
        return finalImage;
    }

    @Override
    public void display(int x, int y, Color color) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return;
        }

        finalImage.setRGB(x, y, color.toARGB());
    }

    @Override
    public void save(String string) {
        try {
            BufferedImage bi = getMyImage();  // retrieve image
            File outputfile = new File(string);
            ImageIO.write(bi, "png", outputfile);
        } catch (IOException e) {
            //Silent fail pour maintenant
        }
    }

}
