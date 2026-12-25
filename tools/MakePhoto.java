import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class MakePhoto {
    public static void main(String[] args) throws Exception {
        new File("images").mkdirs();
        BufferedImage img = new BufferedImage(400, 250, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setColor(args[0].equals("new") ? Color.ORANGE : Color.BLUE);
        g.fillRect(0, 0, 400, 250);
        g.dispose();
        ImageIO.write(img, "jpg", new File("images/attraction-photo.jpg"));
    }
}
