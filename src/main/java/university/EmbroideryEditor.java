package university;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EmbroideryEditor extends JFrame {
    private int rows = 29, cols = 29, cellSize = 20;
    private Color[][] grid = new Color[rows][cols];

    public EmbroideryEditor() {
        setTitle("Редактор вишивки — Олександр");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        for(int i=0; i<rows; i++) for(int j=0; j<cols; j++) grid[i][j] = new Color(245, 245, 220);

        JPanel canvas = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                for(int r=0; r<rows; r++) for(int c=0; c<cols; c++) {
                    g.setColor(grid[r][c]);
                    g.fillRect(c*cellSize, r*cellSize, cellSize, cellSize);
                    g.setColor(Color.LIGHT_GRAY);
                    g.drawRect(c*cellSize, r*cellSize, cellSize, cellSize);
                }
            }
        };
        canvas.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                int r = e.getY()/cellSize, c = e.getX()/cellSize;
                if(r>=0 && r<rows && c>=0 && c<cols) { grid[r][c] = Color.BLACK; repaint(); }
            }
        });
        add(canvas);
        setSize(650, 650);
        setVisible(true);
    }
    public static void main(String[] args) { new EmbroideryEditor(); }
}