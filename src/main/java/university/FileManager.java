
package university;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static java.lang.Thread.sleep;

public class FileManager {
    private static final int STEP = 20;

    public static void save(Model model, File file) throws IOException {
        int w = model.getCols() * STEP;
        int h = model.getRows() * STEP;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();

        Color[][] grid = model.getGrid();
        for (int r = 0; r < model.getRows(); r++) {
            for (int c = 0; c < model.getCols(); c++) {
                g.setColor(grid[r][c]);
                g.fillRect(c * STEP, r * STEP, STEP, STEP);
            }
        }
        g.dispose();
        ImageIO.write(img, "png", file);
    }

    public static void load(Model model, BufferedImage img) throws InterruptedException {
        int newCols = img.getWidth() / STEP;
        int newRows = img.getHeight() / STEP;

        if (newCols == 0 || newRows == 0) {
            newCols = img.getWidth();
            newRows = img.getHeight();
            model.setDimensions(newRows, newCols);
            for (int r = 0; r < newRows; r++) {
                for (int c = 0; c < newCols; c++) {
                    model.getGrid()[r][c] = new Color(img.getRGB(c, r));
                }
            }
        } else {
            model.setDimensions(newRows, newCols);
            for (int r = 0; r < newRows; r++) {
                for (int c = 0; c < newCols; c++) {
                    model.getGrid()[r][c] = new Color(img.getRGB(c * STEP + STEP/2, r * STEP + STEP/2));
                }
            }
        }
    }
}