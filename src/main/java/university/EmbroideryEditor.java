package university;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

public class EmbroideryEditor extends JFrame {
    private Model model;
    private Canvas canvas;
    private Color currentColor = Color.BLACK;
    private JCheckBox cbH = new JCheckBox("Горизонтально"), cbV = new JCheckBox("Вертикально");

    public EmbroideryEditor() {
        setTitle("Редактор вишивки — Автор: Олександр");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new Model(29, 29);
        canvas = new Canvas(model);

        setupTopPanel();
        setupBottomPanel();
        setupCanvasHandlers();

        add(new JScrollPane(canvas), BorderLayout.CENTER);

        loadStartingPattern();
        setSize(950, 800);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void setupTopPanel() {
        JPanel top = new JPanel();
        JButton bNew = new JButton("Нове полотно");
        bNew.addActionListener(e -> createNewCanvasDialog());

        JButton bOpen = new JButton("Відкрити");
        bOpen.addActionListener(e -> openFile());

        JButton bSave = new JButton("Зберегти");
        bSave.addActionListener(e -> saveFile());

        JButton bColor = new JButton("Колір");
        bColor.addActionListener(e -> {
            Color c = JColorChooser.showDialog(this, "Оберіть колір", currentColor);
            if (c != null) currentColor = c;
        });

        JButton bClear = new JButton("Очистити");
        bClear.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Очистити полотно?", "!", 0) == 0) {
                model.initGrid();
                canvas.repaint();
            }
        });

        JButton bEraser = new JButton("Гумка");
        bEraser.addActionListener(e -> {
            currentColor = model.getBgColor();
        });

        top.add(bNew);
        top.add(bOpen);
        top.add(bColor);
        top.add(bEraser);
        top.add(bClear);
        top.add(bSave);
        add(top, BorderLayout.NORTH);
    }

    private void setupBottomPanel() {
        JPanel bot = new JPanel(new GridLayout(2, 1));
        JPanel row1 = new JPanel();
        row1.add(new JLabel("Симетрія:"));
        row1.add(cbH);
        row1.add(cbV);

        JPanel row2 = new JPanel();
        JButton bDH = new JButton("Горизонтально (х2)");
        bDH.addActionListener(e -> {
            model.duplicateHorizontal();
            canvas.updatePreferredSize();
            canvas.repaint();
        });

        JButton bDV = new JButton("Вертикально (х2)");
        bDV.addActionListener(e -> {
            model.duplicateVertical();
            canvas.updatePreferredSize();
            canvas.repaint();
        });

        row2.add(new JLabel("Дублювання:"));
        row2.add(bDH);
        row2.add(bDV);
        bot.add(row1);
        bot.add(row2);
        add(bot, BorderLayout.SOUTH);

        JButton bPlus = new JButton("+");
        bPlus.addActionListener(e -> {
            canvas.setCellSize(canvas.getCellSize() + 2);
            canvas.repaint();
        });

        JButton bMinus = new JButton("-");
        bMinus.addActionListener(e -> {
            canvas.setCellSize(canvas.getCellSize() - 2);
            canvas.repaint();
        });

        row2.add(new JLabel("Масштаб:"));
        row2.add(bPlus);
        row2.add(bMinus);
    }

    private void setupCanvasHandlers() {
        MouseAdapter ma = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                paint(e);
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                paint(e);
            }

            private void paint(MouseEvent e) {
                int c = e.getX() / canvas.getCellSize();
                int r = e.getY() / canvas.getCellSize();
                model.setCell(r, c, currentColor, cbH.isSelected(), cbV.isSelected());
                canvas.repaint();
            }
        };

        canvas.addMouseListener(ma);
        canvas.addMouseMotionListener(ma);
    }

    private void createNewCanvasDialog() {
        JTextField rowsF = new JTextField("29", 5);
        JTextField colsF = new JTextField("29", 5);
        JPanel p = new JPanel();
        p.add(new JLabel("Стовпці:"));
        p.add(colsF);
        p.add(new JLabel("Рядки:"));
        p.add(rowsF);


        if (JOptionPane.showConfirmDialog(this, p, "Розмір", 2) == 0) {
            try {
                model.setDimensions(Integer.parseInt(rowsF.getText()), Integer.parseInt(colsF.getText()));
                canvas.updatePreferredSize();
                canvas.repaint();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Помилка вводу!");
            }
        }
    }

    private void openFile() {
        JFileChooser fc = new JFileChooser("./image");
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Image Files", "png");
        fc.setFileFilter(filter);
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                BufferedImage img = ImageIO.read(fc.getSelectedFile());
                FileManager.load(model, img);
                canvas.updatePreferredSize();
                canvas.repaint();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    private void saveFile() {
        JFileChooser fc = new JFileChooser("./image");

        FileNameExtensionFilter filter = new FileNameExtensionFilter("Image Files", "png");
        fc.setFileFilter(filter);
        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File f = fc.getSelectedFile();
                if (!f.getName().endsWith(".png")) f = new File(f.getPath() + ".png");
                FileManager.save(model, f);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    private void loadStartingPattern() {
        try {
            File f = new File("starting.png");
            if (f.exists()) {
                FileManager.load(model, ImageIO.read(f));
                canvas.updatePreferredSize();
            }
        } catch (Exception e) {
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EmbroideryEditor::new);
    }
}