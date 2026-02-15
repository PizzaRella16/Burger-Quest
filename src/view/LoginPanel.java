package view;
import model.FontLoader;
import controller.MenuButtons;
import model.DatabaseHelper;
import model.PlayerSession;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;

public class LoginPanel extends JPanel{
    private MainFrame mainFrame;
    private PlayerSession session;

    private int selectedCharacter = 0;
    private Image backgroundImage;

    private final JLabel Cleo;
    private final JLabel Leo;

    private final JLabel enterName = new JLabel(" Enter your username ");
    private final JTextField nameField = new JTextField(15);
    private final JLabel enterCharacter = new JLabel(" Select your Chef ");
    private final MenuButtons startBtn = new MenuButtons("Start your adventure!");
    private final MenuButtons backBtn = new MenuButtons("Back");
    private final JPanel chPanel = new JPanel();   //characters image panel
    private final JPanel btnPanel = new JPanel();  //bottom buttons panel

    public LoginPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        session = new  PlayerSession();

        try{
            backgroundImage = ImageIO.read(new File("src/resources/LoginBackground.png"));
        } catch (IOException e) {
            System.out.println("Error loading background image");
            e.printStackTrace();
            this.setBackground(Color.PINK);
        }

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        //enter name text
        enterName.setFont(FontLoader.loadBukhari(50f));
        enterName.setForeground(new Color(255, 234, 199));
        enterName.setPreferredSize(new Dimension(530, 80));
        enterName.setHorizontalAlignment(JTextField.CENTER);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 20, 0);
        add(enterName, gbc);

        //name input field
        nameField.setFont(new Font("Arial", Font.BOLD, 40));
        nameField.setForeground(new Color(86, 0, 0));
        nameField.setHorizontalAlignment(JTextField.CENTER);
        nameField.setBackground(new Color(246, 125, 79));
        nameField.setBorder(BorderFactory.createLineBorder(new Color(252, 82, 155), 4));
        nameField.setPreferredSize(new Dimension(550, 80));
        gbc.gridy = 1;
        add(nameField, gbc);

        //character sel text
        enterCharacter.setFont(FontLoader.loadBukhari(50f));
        enterCharacter.setForeground(new Color(255, 234, 199));
        enterCharacter.setPreferredSize(new Dimension(500, 80));
        enterCharacter.setHorizontalAlignment(JTextField.CENTER);

        gbc.gridy = 2;
        gbc.insets = new Insets(20, 0, 20, 0);
        add(enterCharacter, gbc);

        //character image container
        chPanel.setOpaque(false); // Transparent

        //Cleo
        ImageIcon icon1 = new ImageIcon("src/resources/Cleo.png");
        Cleo = new JLabel(icon1);
        Cleo.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0, 0)));

        Cleo.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                selectedCharacter(1, Cleo, Leo);
                setChef_selected(true);
            }
        });

        chPanel.add(Cleo);
        chPanel.add(Box.createHorizontalStrut(0));

        //Leo
        ImageIcon icon2 = new ImageIcon("src/resources/Leo.png");
        Leo = new JLabel(icon2);
        Leo.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0, 0)));

        Leo.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                selectedCharacter(2, Leo, Cleo);
                setChef_selected(false);
            }
        });

        chPanel.add(Leo);

        gbc.gridy = 3;
        add(chPanel, gbc);

        //bottom buttons panel
        btnPanel.setOpaque(false);

        // 6. Back Button
        backBtn.setPreferredSize(new Dimension(120, 60));
        backBtn.setBorder(BorderFactory.createLineBorder(new Color(86, 0, 0), 3));
        backBtn.setFont(FontLoader.loadBukhari(30f));
        backBtn.addActionListener(e -> mainFrame.showPanel("MENU"));

        btnPanel.add(backBtn);
        btnPanel.add(Box.createHorizontalStrut(1200));
        gbc.insets = new Insets(40, 0, 0, 0);

        //start adventure
        startBtn.setPreferredSize(new Dimension(400, 60));
        startBtn.setBorder(BorderFactory.createLineBorder(new Color(86, 0, 0), 3));
        startBtn.setFont(FontLoader.loadBukhari(30f));
        startBtn.addActionListener(e -> attemptLogin());

        btnPanel.add(startBtn);

        gbc.gridy = 4;
        add(btnPanel, gbc);
    }

    private Boolean chef_selected = true; //yes - cleo , no - leo

    public void setChef_selected(Boolean chef_selected) {
        this.chef_selected = chef_selected;
    }

    public Boolean getChef_selected() {
        return chef_selected;
    }

    private void selectedCharacter(int selCh, JLabel selected, JLabel other) {
        this.selectedCharacter = selCh;

        // Apply the visible border to the one we clicked
        selected.setBorder((BorderFactory.createLineBorder(new Color(255, 24, 121, 255), 3)));

        // Apply the invisible border to the other one (removes previous selection)
        other.setBorder((BorderFactory.createLineBorder(new Color(0, 0, 0, 0), 3)));
    }

    private void attemptLogin(){
        String name = nameField.getText().trim();
        String chef;
        if (getChef_selected() == true){
            chef = "Cleo";
        }
        else{
            chef = "Leo";
        }

        //validation
        if (name.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please enter a name!");
            return;
        }
        if (selectedCharacter == 0){
            JOptionPane.showMessageDialog(this, "Please choose a character!");
            return;
        }

        DatabaseHelper db = new DatabaseHelper();

        if (db.playerExists(name)) {
            int response = JOptionPane.showConfirmDialog(this,
                    "Player '" + name + "' already exists.\nDo you want to overwrite (reset score)?",
                    "Player Exists",
                    JOptionPane.YES_NO_OPTION);

            if (response == JOptionPane.YES_OPTION) {
                db.resetPlayer(name, chef);
                startGame(name);
            } else {
                // User said No, so we do nothing (let them change name)
                nameField.setText("");
                nameField.requestFocus();
            }
        } else {
            // New Player
            db.createPlayer(name, chef);
            startGame(name);
        }
    }

    private void startGame(String name) {
        // Save to Session
        session.setPlayerName(name);
        String chefSelect;
        if (getChef_selected() == true){
            chefSelect = "Cleo";
        }
        else{
            chefSelect = "Leo";
        }
        session.setCharacterChoice(chefSelect);

        // Go to game
        mainFrame.startGame(session);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
