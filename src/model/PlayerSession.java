package model;

public class PlayerSession {
    private String playerName;
    private String characterChoice;      //Cleo or Leo
    private int currentScore;

    public PlayerSession(String playerName, String characterChoice, int currentScore) {
        this.playerName = playerName;
        this.characterChoice = characterChoice;
        this.currentScore = currentScore;
    }

    public PlayerSession() {

    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    public void setCharacterChoice(String characterChoice) {
        this.characterChoice = characterChoice;
    }
    public void setCurrentScore(int currentScore) {
        this.currentScore = currentScore;
    }

    public String getPlayerName() {
        return playerName;
    }
    public String getCharacterChoice() {
        return characterChoice;
    }
    public int getCurrentScore() {
        return currentScore;
    }
}
