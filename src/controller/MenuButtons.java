package controller;

import model.FontLoader;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MenuButtons extends JButton{
    private Color colorTop = new Color(246, 125, 79);
    private Color colorBottom = new Color(252, 82, 155);

    private Color hoverColor = new Color(86, 0, 0, 100);
    private boolean isHovered = false;

    public MenuButtons(String text){
        super(text);

        this.setContentAreaFilled(false);
        this.setFocusPainted(false);
        this.setBorderPainted(true);
        this.setBorder(BorderFactory.createLineBorder(new Color(67, 21, 0), 8));
        this.setForeground(new Color(67, 21, 0));
//        this.setBackground(new Color(213, 149, 123));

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

        GradientPaint gradient = new GradientPaint(
                0, 0, colorTop,
                0, getHeight(), colorBottom
        );

        g2.setPaint(gradient);
        g2.fillRect(0, 0, getWidth(), getHeight());

        if (isHovered) {
            g.setColor(hoverColor);
            g.fillRect(0, 0, getWidth(), getHeight());
        }
        super.paintComponent(g);
    }
}
/*
    Creating the menu buttons, with gradient, custom font and hover,
        extending a normal JButton
 */
