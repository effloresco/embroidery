package university;

import javax.swing.*;
import java.awt.*;

public class Canvas extends JPanel {
    private Model model;
    private int cellSize = 20;

    public Canvas(Model model) {
        this.model = model;
        setBackground(Color.WHITE);
        updatePreferredSize();
    }

    public void setCellSize(int size) {
        this.cellSize = Math.max(2, size);
        updatePreferredSize();
    }

    public int getCellSize() {
        return cellSize;
    }

    public void updatePreferredSize() {
        setPreferredSize(new Dimension(model.getCols() * cellSize, model.getRows() * cellSize));
        revalidate();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Color[][] grid = model.getGrid();
        for (int r = 0; r < model.getRows(); r++) {
            for (int c = 0; c < model.getCols(); c++) {
                g.setColor(grid[r][c]);
                g.fillRect(c * cellSize, r * cellSize, cellSize, cellSize);
                if (cellSize > 4) {
                    g.setColor(Color.LIGHT_GRAY);
                    g.drawRect(c * cellSize, r * cellSize, cellSize, cellSize);
                }
            }
        }
    }
}
