package model;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SceneCreate {
    public static List<Scene> createScenes() {
        List<Scene> scenes = new ArrayList<>();

        Image king_h = null; Image king_r = null;

        Image bakery_h = null; Image bakery_h2 = null; Image bakery_r = null;

        Image penguin_h = null; Image penguin_q = null; Image penguin_g = null; Image penguin_b = null;

        Image quikka_h = null; Image quikka_q = null; Image quikka_g = null; Image quikka_b = null;

        Image cow_h = null; Image cow_q = null; Image cow_g = null; Image cow_b = null;

        Image mice_h = null; Image mice_q = null;Image mice_g = null; Image mice_b = null;

        Image tomato_h = null; Image tomato_q = null; Image tomato_g = null; Image tomato_b = null;

        Image seagull_h = null; Image seagull_q = null; Image seagull_g = null; Image seagull_b = null;





        try{
            king_h = ImageIO.read(new File("src/resources/scenes/king_hello.png"));
            king_r = ImageIO.read(new File("src/resources/scenes/king_result.png"));

            bakery_h = ImageIO.read(new File("src/resources/scenes/bakery_hello.png"));
            bakery_h2 = ImageIO.read(new File("src/resources/scenes/bakery_hello2.png"));
            bakery_r = ImageIO.read(new File("src/resources/scenes/bakery_result.png"));

            penguin_h = ImageIO.read(new File("src/resources/scenes/penguin_hello.png"));
            penguin_q = ImageIO.read(new File("src/resources/scenes/penguin_quest.png"));
            penguin_g = ImageIO.read(new File("src/resources/scenes/penguin_good.png"));
            penguin_b = ImageIO.read(new File("src/resources/scenes/penguin_bad.png"));

            quikka_h = ImageIO.read(new File("src/resources/scenes/quikka_hello.png"));
            quikka_q = ImageIO.read(new File("src/resources/scenes/quikka_quest.png"));
            quikka_g = ImageIO.read(new File("src/resources/scenes/quikka_good.png"));
            quikka_b = ImageIO.read(new File("src/resources/scenes/quikka_bad.png"));

            cow_h = ImageIO.read(new File("src/resources/scenes/cow_hello.png"));
            cow_q = ImageIO.read(new File("src/resources/scenes/cow_quest.png"));
            cow_g = ImageIO.read(new File("src/resources/scenes/cow_good.png"));
            cow_b = ImageIO.read(new File("src/resources/scenes/cow_bad.png"));

            mice_h = ImageIO.read(new File("src/resources/scenes/mice_hello.png"));
            mice_q = ImageIO.read(new File("src/resources/scenes/mice_quest.png"));
            mice_g = ImageIO.read(new File("src/resources/scenes/mice_good.png"));
            mice_b = ImageIO.read(new File("src/resources/scenes/mice_bad.png"));

            tomato_h = ImageIO.read(new File("src/resources/scenes/tomato_hello.png"));
            tomato_q = ImageIO.read(new File("src/resources/scenes/tomato_quest.png"));
            tomato_g = ImageIO.read(new File("src/resources/scenes/tomato_good.png"));
            tomato_b = ImageIO.read(new File("src/resources/scenes/tomato_bad.png"));

            seagull_h = ImageIO.read(new File("src/resources/scenes/seagull_hello.png"));
            seagull_q = ImageIO.read(new File("src/resources/scenes/seagull_quest.png"));
            seagull_g = ImageIO.read(new File("src/resources/scenes/seagull_good.png"));
            seagull_b = ImageIO.read(new File("src/resources/scenes/seagull_bad.png"));

        } catch (IOException e) {
            System.out.println("Error loading background image");
            e.printStackTrace();
        }

        File regal = new File("src/resources/sounds/regal.wav");
        File good = new  File("src/resources/sounds/good.wav");
        File bad = new  File("src/resources/sounds/bad.wav");

        scenes.add(new Scene(king_h, king_h, king_r, king_r, "Let's get it done", "Your wish is my command", regal, null, null, 0, 0, false));
        scenes.add(new Scene(bakery_h, bakery_h2, bakery_r, bakery_r, "Thanks!", "I trust you!", null, good, good, 200, 200, false));
        scenes.add(new Scene(penguin_h, penguin_q, penguin_g, penguin_b, "Antarctica", "Arctic", null, good,bad, 300, -100, false));
        scenes.add(new Scene(quikka_h, quikka_q, quikka_g, quikka_b, "Quikka","Pademelon", null, good, bad, 250, 80, false));
        scenes.add(new Scene(cow_h, cow_q, cow_b, cow_g, "Milk", "Water", null, bad, good, -20, 666, false));
        scenes.add(new Scene(tomato_h, tomato_q, tomato_b, tomato_g, "South Carolina", "Buzău", null, bad, good, 90, 270, false));
        scenes.add(new Scene(mice_h, mice_q, mice_g, mice_b, "Parmesan", "Mozzarella", null, good, bad, 350, 190, false));
        scenes.add(new Scene(seagull_h, seagull_q, seagull_b, seagull_g, "bird", "fish", null, good, good, 100, 200, true));
        //scenes.add(new Scene(null, null, null, null, null, null,  null, null, null, 0, 0, true)); //dummy scene to trigger final panel

        return scenes;
    }

}
/*
Scenes and their items:
intro - King
1. Bakery
    Bread - 400pts
2. Penguin landscape
    A. Iceberg Salad - 300pts
    B. Rotten fish   - -100pts
3. Forest friend
    A. Onion - 250pts
    B. Chestnuts - 80pts
3. Happy Cow
    A. Beef Patty - 666pts
    B. Grass - -20pts
4. Farming Lady
    A. Rice patty - 90pts
    B. Tomato "Inima de Bou" - 270 points
5. Cheese Expert
    A. Cheddar Cheese - 350pts
    B. Mascarpone - 190pts
6. Sauce Seagull
    A. Average sauce - 100pts
    B. Awesome sauce - 200pts
 */