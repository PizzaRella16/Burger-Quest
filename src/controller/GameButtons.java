package controller;

import model.FontLoader;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;

public class GameButtons extends JButton{

    private Color color = new Color(0, 0, 0, 128);
    private Color hoverColor = new Color(0, 0, 0, 170);
    private boolean isHovered = false;

    public GameButtons(String text){
        super(text);

        this.setContentAreaFilled(false);
        this.setFocusPainted(false);
        this.setBorderPainted(true);
//        this.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0), 4));

        var outerBorder = BorderFactory.createLineBorder(new Color(0, 0, 0), 4);

        var innerPadding = new EmptyBorder(10, 25, 10, 25);

        this.setBorder(new CompoundBorder(outerBorder, innerPadding));

        this.setForeground(new Color(211, 211, 211));
        this.setFont(FontLoader.loadBukhari(60));
        this.setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }
        });
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (isHovered) {
            g2.setColor(hoverColor);
        } else {
            g2.setColor(color);
        }

        g2.fillRect(0, 0, getWidth(), getHeight());

        super.paintComponent(g);
    }
}

