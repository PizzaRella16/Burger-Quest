package view;
import model.FontLoader;
import controller.MenuButtons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class MenuPanel extends JPanel {

    private Image backgroundImage;
    private MainFrame mainFrame;

    private final MenuButtons startButton = new MenuButtons("Start");
    private final MenuButtons leaderButton = new MenuButtons("Leaderboard");
    private final MenuButtons exitButton = new MenuButtons("Exit");

    public MenuPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        try{
            backgroundImage = ImageIO.read(new File("src/resources/MenuBackground.png"));
        } catch (IOException e) {
            System.out.println("Error loading background image");
            e.printStackTrace();
            this.setBackground(Color.PINK);
        }

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        //adding start button
        startButton.setPreferredSize(new Dimension(430, 130));
       gbc.gridx = 0;
       gbc.gridy = 0;
       gbc.insets = new Insets(450, 0, 20, 0);
        this.add(startButton,gbc);

        //add leaderboard button
        leaderButton.setPreferredSize(new Dimension(430, 130));
       gbc.gridy = 1;
       gbc.insets = new Insets(0, 0, 40, 0);
        this.add(leaderButton,gbc);

        this.startButton.addActionListener(e -> mainFrame.showPanel("LOGIN"));
        this.leaderButton.addActionListener(e -> mainFrame.showPanel("LEADERBOARD"));

        //add exit button
        exitButton.setPreferredSize(new Dimension(120, 60));
        exitButton.setBorder(BorderFactory.createLineBorder(new Color(86, 0, 0), 3));
        exitButton.setFont(FontLoader.loadBukhari(30f));
        exitButton.addActionListener(e -> mainFrame.exit());

        gbc.gridy = 2;
        gbc.insets = new Insets(220, 0, 20, 1605);
        add(exitButton, gbc);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public void addActionListener(ActionListener startListener,
                                  ActionListener leaderboardListener,
                                  ActionListener exitListener) {
        startButton.addActionListener(startListener);
        leaderButton.addActionListener(leaderboardListener);
        exitButton.addActionListener(exitListener);
    }
}
