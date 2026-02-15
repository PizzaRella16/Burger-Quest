package view;
import controller.MenuButtons;
import model.FontLoader;
import model.PlayerSession;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class FinalPanel extends JPanel{
    private MainFrame mainFrame;
    private PlayerSession session;

    private Image backgroundImage;

    private final JLabel titleLabel = new JLabel("text here");
    private JLabel scoreLabel = new JLabel("Score: 0");
    private final MenuButtons backBtn = new MenuButtons("Back");
    private final  MenuButtons exitBtn = new MenuButtons("Exit");

    private final JPanel btnPanel = new JPanel();   //bottom buttons panel

    public FinalPanel(MainFrame mainFrame, PlayerSession session) {
        this.mainFrame = mainFrame;
        this.session = session;

        //background added in GameController

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        //custom title text
        titleLabel.setFont(FontLoader.loadBukhari(80f));
        titleLabel.setForeground(new Color(255, 234, 199));
        titleLabel.setPreferredSize(new Dimension(1200, 80));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(40, 0, 160, 0);

        add(titleLabel, gbc);

        //custom score text
        scoreLabel.setFont(FontLoader.loadBukhari(80f));
        scoreLabel.setForeground(new Color(210, 100, 5));
        scoreLabel.setPreferredSize(new Dimension(530, 80));

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 20, 1200);

        add(scoreLabel, gbc);

        //bottom buttons panel
        btnPanel.setOpaque(false);

        //back button -> to main menu
        backBtn.setPreferredSize(new Dimension(120, 60));
        backBtn.setBorder(BorderFactory.createLineBorder(new Color(86, 0, 0), 3));
        backBtn.setFont(FontLoader.loadBukhari(30f));
        backBtn.addActionListener(e -> mainFrame.showPanel("MENU"));


        btnPanel.add(backBtn);
        btnPanel.add(Box.createHorizontalStrut(1200));
        gbc.insets = new Insets(620, 0, 0, 0);

        //exit button -> exit program
        exitBtn.setPreferredSize(new Dimension(120, 60));
        exitBtn.setBorder(BorderFactory.createLineBorder(new Color(86, 0, 0), 3));
        exitBtn.setFont(FontLoader.loadBukhari(30f));
        exitBtn.addActionListener(e -> mainFrame.exit());

        btnPanel.add(exitBtn);

        gbc.gridy = 3;
        add(btnPanel, gbc);

        setVisible(true);
    }

    public void updateFinalScreen(int score){
        setScoreLabel(score);
        if(score <= 750){
            setTitleLabel("Have you even tried?!");
            loadBackground(1);              //worst
        }
        else if (score > 750 && score <= 1900){
            setTitleLabel("You did your best I guess");
            loadBackground(2);              //average
        }
        else if(score > 1900 && score <2236){
            setTitleLabel("Splendid work!");
            loadBackground(3);              //good
        }
        else{
            setTitleLabel("You are the chosen one!");   //max score of 2236
            loadBackground(4);              //best
        }
    }

    public void setTitleLabel(String title){
        titleLabel.setText(title);
    }
    public void setScoreLabel(int score){ scoreLabel.setText("Score: " + score); }

    public void loadBackground(int id){
        String character = session.getCharacterChoice();

        try{
            if ("Cleo".equals(character)) {
                switch (id){
                    case 1: backgroundImage = ImageIO.read(new File("src/resources/final/badCleo.png"));
                            break;
                    case 2: backgroundImage = ImageIO.read(new File("src/resources/final/averageCleo.png"));
                            break;
                    case 3: backgroundImage = ImageIO.read(new File("src/resources/final/goodCleo.png"));
                            break;
                    case 4: backgroundImage = ImageIO.read(new File("src/resources/final/bestCleo.png"));
                    break;
                }
            }
            else{
                switch (id){
                    case 1: backgroundImage = ImageIO.read(new File("src/resources/final/badLeo.png"));
                        break;
                    case 2: backgroundImage = ImageIO.read(new File("src/resources/final/averageLeo.png"));
                        break;
                    case 3: backgroundImage = ImageIO.read(new File("src/resources/final/goodLeo.png"));
                        break;
                    case 4: backgroundImage = ImageIO.read(new File("src/resources/final/bestLeo.png"));
                        break;
                }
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
}
