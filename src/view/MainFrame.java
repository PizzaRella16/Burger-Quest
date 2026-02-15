package view;
import controller.GameController;
import model.GameModel;
import model.SceneCreate;
import model.PlayerSession;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private PlayerSession session;
    private JPanel mainPanel;
    private CardLayout cardLayout;

    public MainFrame(){
        this.setTitle("Burger Quest");
        this.setMinimumSize(new Dimension(1920, 1000));
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        //this.setUndecorated(true); - for full screen
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        MenuPanel menuPanel = new MenuPanel(MainFrame.this);
        LoginPanel loginPanel = new LoginPanel(MainFrame.this);
        LeaderboardPanel leaderboardPanel = new LeaderboardPanel(MainFrame.this);

        mainPanel.add(menuPanel, "MENU");
        mainPanel.add(leaderboardPanel, "LEADERBOARD");
        mainPanel.add(loginPanel, "LOGIN");

        this.add(mainPanel);
        showPanel("MENU");
        this.setVisible(true);
    }

    public void showPanel(String panelName){

        cardLayout.show(mainPanel, panelName);

        for (Component comp : mainPanel.getComponents()) {
            if (comp instanceof LeaderboardPanel && panelName.equals("LEADERBOARD")) {
                ((LeaderboardPanel) comp).refreshTable();
            }
        }
    }

    public void startGame(PlayerSession session){
        this.session = session;
        GamePanel gamePanel = new GamePanel(session);
        mainPanel.add(gamePanel, "GAME");

        GameModel gameModel = new GameModel(SceneCreate.createScenes());
        FinalPanel finalPanel = new FinalPanel(MainFrame.this, session);
        mainPanel.add(finalPanel, "FINAL");

        new GameController(gameModel, gamePanel, finalPanel, this, session);

        showPanel("GAME");
    }

    public void exit(){
        this.dispose();
    }
}

/*
*
*   This is the main frame, that help switching between 4 card panels: menu panel, login page,
*  game panel (the main action), and leaderboard panel. I implemented this so it will have only one window
*  and swap its contents, rather that having a separate window for each element, that opens and closes
*
* */