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
    private JPanel canvas;

    public EmbroideryEditor() {
        setTitle("Редактор вишивки — Автор: Олександр");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initGrid(rows, cols);
        setupUI();
        loadStart();
        setSize(800, 750);
        setLocationRelativeTo(null);
        setVisible(true);
        setupBottomPanel();
    }

    private void initGrid(int r, int c) {
        rows = r;
        cols = c;
        grid = new Color[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                grid[i][j] = new Color(245, 245, 220);
    }

    private void setupUI() {
        JPanel top = new JPanel();
        JButton bOpen = new JButton("Відкрити PNG");
        bOpen.addActionListener(e -> openFile());
        JButton bSave = new JButton("Зберегти як...");
        bSave.addActionListener(e -> saveFile());
        JButton bCol = new JButton("Колір");
        bCol.addActionListener(e -> {
            Color c = JColorChooser.showDialog(null, "Колір", curCol);
            if (c != null) curCol = c;
        });
        JButton bPlus = new JButton("+");
        bPlus.addActionListener(e -> {
            cellSize += 2;
            updateCanvas();
        });
        JButton bMinus = new JButton("-");
        bMinus.addActionListener(e -> {
            cellSize = Math.max(2, cellSize - 2);
            updateCanvas();
        });
        top.add(bPlus);
        top.add(bMinus);

        top.add(bOpen);
        top.add(bCol);
        top.add(bSave);
        top.add(cbH);
        top.add(cbV);
        add(top, BorderLayout.NORTH);

        canvas = new JPanel() {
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
                    canvas.repaint();
                }
            }
        };

        canvas.addMouseListener(ma);
        canvas.addMouseMotionListener(ma);
        JScrollPane sp = new JScrollPane(canvas);
        add(sp, BorderLayout.CENTER);
    }

    private void updateCanvas() {
        canvas.setPreferredSize(new Dimension(cols * cellSize, rows * cellSize));
        canvas.revalidate();
        canvas.repaint();
    }

    private void mapImg(BufferedImage img) {
        int s = 20;
        initGrid(img.getHeight() / s, img.getWidth() / s);
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                grid[r][c] = new Color(img.getRGB(c * s + s / 2, r * s + s / 2));
    }

    private void openFile() {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                mapImg(ImageIO.read(fc.getSelectedFile()));
                canvas.repaint();
            } catch (Exception e) {
            }
        }
    }

    private void saveFile() {
        JFileChooser fc = new JFileChooser();
        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                BufferedImage img = new BufferedImage(cols * 20, rows * 20, BufferedImage.TYPE_INT_RGB);
                Graphics2D g = img.createGraphics();
                for (int r = 0; r < rows; r++)
                    for (int c = 0; c < cols; c++) {
                        g.setColor(grid[r][c]);
                        g.fillRect(c * 20, r * 20, 20, 20);
                    }
                ImageIO.write(img, "png", fc.getSelectedFile());
            } catch (Exception e) {
            }
        }
    }

    private void loadStart() {
        try {
            File f = new File("starting.png");
            if (f.exists()) mapImg(ImageIO.read(f));
        } catch (Exception e) {
        }
    }

    private void setupBottomPanel() {
        JPanel bot = new JPanel();
        JButton bDupH = new JButton("Гор. x2");
        bDupH.addActionListener(e -> {
            Color[][] n = new Color[rows][cols * 2];
            for (int r = 0; r < rows; r++) {
                System.arraycopy(grid[r], 0, n[r], 0, cols);
                System.arraycopy(grid[r], 0, n[r], cols, cols);
            }
            grid = n; cols *= 2; updateCanvas();
        });

        JButton bDupV = new JButton("Вер. x2");
        bDupV.addActionListener(e -> {
            Color[][] n = new Color[rows * 2][cols];
            for (int r = 0; r < rows; r++) {
                n[r] = grid[r].clone();
                n[r + rows] = grid[r].clone();
            }
            grid = n; rows *= 2; updateCanvas();
        });

        bot.add(new JLabel("Дублювання:"));
        bot.add(bDupH); bot.add(bDupV);
        add(bot, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        new EmbroideryEditor();
    }
}