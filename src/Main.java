import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Collections;

public class Main {
    public static void main(String[] args) throws IOException {

        File folder = new File("images");
        File[] listOfFiles = folder.listFiles();
        if (listOfFiles != null) {
            for (File file : listOfFiles) {
                if (file.isFile()) {
                    BufferedImage img = ImageIO.read(file);
                    System.out.println(file.getName());
                    imageToAscii(img);
                }
            }
        }
    }

    private static void imageToAscii(BufferedImage img) {
        String fart = "#@$MN[%}+&;:.` ";
        char[] ascii = new char[fart.length()];
        for (int i = 0; i < ascii.length; i++) {
            ascii[i] = fart.charAt(ascii.length - 1 - i);
        }

        int imgWidth = img.getWidth();
        int imgHeight = img.getHeight();
        System.out.println(imgWidth + " x " + imgHeight);
        int rows = 50;
        int cols = rows * imgHeight / imgWidth/3;
        int scaleX = imgWidth / rows + 1;
        int scaleY = imgHeight / cols + 1;
        double[][] grid = new double[rows][cols];
        int max = 0;
        for (int i = 0; i < imgWidth; i++) {
            for (int j = 0; j < imgHeight; j++) {
                grid[i / scaleX][j / scaleY] += brightness(img.getRGB(i, j));
                if (grid[i / scaleX][j / scaleY] > max) {
                    max = (int) grid[i / scaleX][j / scaleY];
                }
            }
        }
        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                int idx = (int) (grid[i][j] * (ascii.length - 2) / max);
                if (grid[i][j] == 0) {
                    idx = 0;
                } else {
                    idx++;
                }
                System.out.print(ascii[idx]);
            }
            System.out.println();
        }
    }

    public static double brightness(int n) {
        Color c = new Color(n);
        return (c.getRed() * 0.2126 + c.getGreen() * 0.7152 + c.getBlue() * 0.0722) / 255.0;
    }
}