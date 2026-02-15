package controller;
import model.*;
import view.FinalPanel;
import view.GamePanel;
import view.MainFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class GameController {
    private GameModel model;
    private GamePanel view;
    private FinalPanel viewFinal;
    private MainFrame mainFrame;
    private PlayerSession session;
    private makeSound sound =  new makeSound();

    private SceneStep lastStep = null;
    private Scene lastHelloScene = null;

    public GameController(GameModel model, GamePanel view, FinalPanel viewFinal,  MainFrame mainFrame, PlayerSession session) {
        this.view = view;
        this.viewFinal = viewFinal;
        this.model = model;
        this.mainFrame = mainFrame;
        this.session = session;

        ActionListener nextAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean isLastScene = model.getScene().getIsLast();
                boolean isResultStep = model.getStep() == SceneStep.RESULT;

                if (isLastScene && isResultStep) {
                    finishGame(); // Go to Final Screen
                } else {
                    model.next(); // Go to Next Step/Scene
                    updateView();
                }
            }
        };

        ActionListener btnAListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                model.answerA();
                playSoundA();
                updateView();
            }
        };

        ActionListener btnBListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                model.answerB();
                playSoundB();
                updateView();
            }
        };

        view.addActionListener(nextAction, btnAListener, btnBListener);
    }

    private void finishGame() {
        DatabaseHelper db = new DatabaseHelper();

        // Use session.getPlayerName() instead of view.getName()
        db.updateScore(session.getPlayerName(), model.getScore());

        viewFinal.updateFinalScreen(model.getScore());
        mainFrame.showPanel("FINAL");
    }

    private void updateView() {
        SceneStep step = model.getStep();
        Scene scene = model.getScene();

        if (step == SceneStep.HELLO && scene != lastHelloScene) {
            playHelloSound(scene);
            lastHelloScene = scene;
        }

        switch (step) {
            case HELLO -> {
                view.showHello(scene.getHelloImage());
            }

            case QUESTION -> {
                view.showQuestion(scene.getQuestionImage(), scene.getOpAtext(), scene.getOpBtext());
            }

            case RESULT -> {
                if (model.isFinalAnswerA()) {
                    view.showItem(scene.getItemA());
                } else {
                    view.showItem(scene.getItemB());
                }
            }
            case null -> view.showHello(scene.getHelloImage());
        }
    }

    private void playHelloSound(Scene scene) {
        if (scene.getHelloSound() == null) return;
        try {
            sound.playSound(scene.getHelloSound());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playSoundA(){
        File f = model.getScene().getASound();
        if (f == null) return;
        try {
            sound.playSound(f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playSoundB(){
        File f = model.getScene().getBSound();
        if (f == null) return;
        try {
            sound.playSound(f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
