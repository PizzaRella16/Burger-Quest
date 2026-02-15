package view;
import model.PlayerSession;
import model.Scene;
import controller.GameButtons;

import view.LoginPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.border.EmptyBorder;

public class GamePanel extends JPanel{
    private PlayerSession session;
    private Image backgroundImage;

    private GameButtons nextButton = new GameButtons("Next");
    private GameButtons buttonA = new GameButtons("A") ;
    private GameButtons buttonB = new GameButtons("B") ;

    private final JPanel btnPanel = new JPanel();

    public GamePanel(PlayerSession session) {
        this.session = session;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        this.setBorder(new EmptyBorder(20, 300, 20, 300));

        loadLetter();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 5.0;
        gbc.weighty = 5.0;

        gbc.insets = new Insets(0, 0, 20, 20);
        gbc.anchor = GridBagConstraints.SOUTHWEST;
        buttonA.setMargin(new Insets(10, 10, 10, 10));
        buttonA.setVisible(false);
        this.add(buttonA, gbc);

        gbc.insets = new Insets(0, 20, 20, 0);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.SOUTHEAST;
        buttonB.setMargin(new Insets(10, 10, 10, 10));
        buttonB.setVisible(false);
        this.add(buttonB, gbc);

        gbc.insets = new Insets(0, 20, 20, 0);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.SOUTH;
        nextButton.setMargin(new Insets(10, 10, 10, 10));
        this.add(nextButton, gbc);
    }

    private void loadLetter() {
        String character = session.getCharacterChoice();

        try{
            if ("Cleo".equals(character)) {
                backgroundImage = ImageIO.read(new File("src/resources/DearCleo.png"));
            }
            else{
                backgroundImage = ImageIO.read(new File("src/resources/DearLeo.png"));
            }

        } catch (IOException e) {
            System.out.println("Error loading background image");
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public String getCharacter() {
        return session.getCharacterChoice();
    }

    public void addActionListener(ActionListener nextListener,
                                  ActionListener buttonAListener,
                                  ActionListener buttonBListener) {
        nextButton.addActionListener(nextListener);
        buttonA.addActionListener(buttonAListener);
        buttonB.addActionListener(buttonBListener);
    }

    public void showHello(Image img){
        backgroundImage = img;
        setButtons(true, false, false);     //only next button
        repaint();
    }

    public void showQuestion(Image img, String opAtext, String opBtext){
        backgroundImage = img;
        setButtons(false, true, true);     //only questions answers button
        buttonA.setText(opAtext);
        buttonB.setText(opBtext);
        repaint();
    }

    public void showItem(Image img){
        backgroundImage = img;
        setButtons(true, false, false);     //only next button
        repaint();
    }

    private void setButtons(boolean next, boolean a, boolean b){
        nextButton.setVisible(next);
        buttonA.setVisible(a);
        buttonB.setVisible(b);
    }

    public void setButtonA(String text){
        buttonA.setText(text);
    }

    public void setButtonB(String text){
        buttonB.setText(text);
    }

}
