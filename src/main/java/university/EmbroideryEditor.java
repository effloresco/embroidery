package university;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class EmbroideryEditor extends JFrame {
    private int rows = 29, cols = 29, cellSize = 20;
    private Color[][] grid;
    private Color curCol = Color.BLACK;
    private JCheckBox cbH = new JCheckBox("Гор. сим."), cbV = new JCheckBox("Вер. сим.");

    public EmbroideryEditor() {
        setTitle("Редактор вишивки — Олександр");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        loadStart();

        JPanel top = new JPanel();
        JButton bCol = new JButton("Колір");
        bCol.addActionListener(e -> {
            Color c = JColorChooser.showDialog(null, "Колір", curCol);
            if (c != null) curCol = c;
        });
        top.add(bCol);
        top.add(cbH);
        top.add(cbV);
        add(top, BorderLayout.NORTH);

        JPanel canvas = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                for (int r = 0; r < rows; r++)
                    for (int c = 0; c < cols; c++) {
                        g.setColor(grid[r][c]);
                        g.fillRect(c * cellSize, r * cellSize, cellSize, cellSize);
                        g.setColor(Color.LIGHT_GRAY);
                        g.drawRect(c * cellSize, r * cellSize, cellSize, cellSize);
                    }
            }
        };

        MouseAdapter ma = new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                paint(e);
            }

            public void mouseDragged(MouseEvent e) {
                paint(e);
            }

            private void paint(MouseEvent e) {
                int r = e.getY() / cellSize, c = e.getX() / cellSize;
                if (r >= 0 && r < rows && c >= 0 && c < cols) {
                    grid[r][c] = curCol;
                    if (cbH.isSelected()) grid[rows - 1 - r][c] = curCol;
                    if (cbV.isSelected()) grid[r][cols - 1 - c] = curCol;
                    repaint();
                }
            }
        };

        canvas.addMouseListener(ma);
        canvas.addMouseMotionListener(ma);
        add(canvas, BorderLayout.CENTER);
        setSize(700, 750);
        setVisible(true);
    }

    private void loadStart() {
        try {
            File f = new File("starting.png");
            if (!f.exists()) {
                grid = new Color[rows][cols];
                return;
            }
            BufferedImage img = ImageIO.read(f);
            cols = img.getWidth() / 20;
            rows = img.getHeight() / 20;
            grid = new Color[rows][cols];
            for (int r = 0; r < rows; r++)
                for (int c = 0; c < cols; c++)
                    grid[r][c] = new Color(img.getRGB(c * 20 + 10, r * 20 + 10));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new EmbroideryEditor();
    }
}