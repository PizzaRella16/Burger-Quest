package model;

import java.awt.*;
import java.io.File;

public class Scene {
    private Image helloImage;
    private Image questionImage;
    private Image itemA;
    private Image itemB;

    private String opAtext;
    private String opBtext;

    private int pointsA;
    private int pointsB;

    private File helloSound;
    private File ASound;
    private File BSound;

    private Boolean isLast = false;

    public Scene(Image helloImage, Image questionImage, Image itemA, Image itemB,
                 String opAtext, String opBtext,
                 File  helloSound, File ASound, File BSound,
                 int pointsA, int pointsB, Boolean isLast){
        this.helloImage = helloImage;
        this.questionImage = questionImage;
        this.itemA = itemA;
        this.itemB = itemB;
        this.opAtext = opAtext;
        this.opBtext = opBtext;
        this.helloSound  = helloSound;
        this.ASound = ASound;
        this.BSound = BSound;
        this.pointsA = pointsA;
        this.pointsB = pointsB;
        this.isLast = isLast;
    }

    public Image getHelloImage() {
        return helloImage;
    }
    public Image getQuestionImage() {
        return questionImage;
    }
    public Image getItemA() {
        return itemA;
    }
    public Image getItemB() {
        return itemB;
    }
    public String getOpAtext() {
        return opAtext;
    }
    public String getOpBtext() {
        return opBtext;
    }
    public File getHelloSound() {
        return helloSound;
    }
    public File getASound() {
        return ASound;
    }
    public File getBSound() {
        return BSound;
    }
    public int getPointsA() {
        return pointsA;
    }
    public int getPointsB() {
        return pointsB;
    }
    public Boolean getIsLast() {
        return isLast;
    }

}
