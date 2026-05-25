package university;

import java.awt.Color;

public class Model {
    private int rows, cols;
    private Color[][] grid;
    private final Color bgColor = new Color(245, 245, 220);

    public Model(int rows, int cols) {
        setDimensions(rows, cols);
    }

    public void setDimensions(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        initGrid();
    }

    public void initGrid() {
        grid = new Color[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) grid[i][j] = bgColor;
        }
    }

    public void setCell(int r, int c, Color color, boolean hSym, boolean vSym) {
        if (r >= 0 && r < rows && c >= 0 && c < cols) {
            grid[r][c] = color;
            if (hSym) grid[rows - 1 - r][c] = color;
            if (vSym) grid[r][cols - 1 - c] = color;
            if (hSym && vSym) grid[rows - 1 - r][cols - 1 - c] = color;
        }
    }

    public void duplicateHorizontal() {
        Color[][] next = new Color[rows][cols * 2];
        for (int r = 0; r < rows; r++) {
            System.arraycopy(grid[r], 0, next[r], 0, cols);
            System.arraycopy(grid[r], 0, next[r], cols, cols);
        }
        grid = next;
        cols *= 2;
    }

    public void duplicateVertical() {
        Color[][] next = new Color[rows * 2][cols];
        for (int r = 0; r < rows; r++) {
            next[r] = grid[r].clone();
            next[r + rows] = grid[r].clone();
        }
        grid = next;
        rows *= 2;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public Color[][] getGrid() {
        return grid;
    }

    public Color getBgColor() {
        return bgColor;
    }
}