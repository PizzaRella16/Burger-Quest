package model;

import java.util.List;

public class GameModel {
    private List<Scene> scenes;
    private int stageIndex = 0;
    private int score = 0;
    private SceneStep step = SceneStep.HELLO;
    private boolean finalAnswerA;

    public GameModel(List<Scene> scenes){
        this.scenes = scenes;
    }

    public Scene getScene(){
        return getScenes().get(stageIndex);
    }

    public void answerA(){
        setScore(getScene().getPointsA() + getScore());
        this.finalAnswerA = true;
        step = SceneStep.RESULT;
    }

    public void answerB(){
        setScore(getScene().getPointsB() + getScore());
        this.finalAnswerA = false;
        step = SceneStep.RESULT;
    }

    public void next(){
        if (step == SceneStep.HELLO){
            step = SceneStep.QUESTION;
        }else if (step == SceneStep.RESULT){
            stageIndex++;
            step = SceneStep.HELLO;
        }
    }

    //
    public SceneStep getStep(){
        return step;
    }
    public boolean isFinalAnswerA(){
        return finalAnswerA;
    }
    public int getScore(){
        return score;
    }
    public void setScore(int score){
        this.score = score;
    }
    public List<Scene> getScenes(){
        return scenes;
    }
    public int getStageIndex(){
        return stageIndex;
    }
}
