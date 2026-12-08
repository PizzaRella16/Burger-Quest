# 🍔 Burger Quest

A 2D story-driven desktop game written in Java. You play a young chef who has just finished culinary school. The King wants the perfect burger, and to prove yourself you must travel the kingdom, meet seven quirky characters and collect the best ingredients. Choose well and you become a legend. Choose badly and the King will let you know.

## ✨ Features

- **Two playable chefs**, Cleo and Leo, with their own artwork and their own endings
- **Seven story scenes** with a baker, a penguin, a quokka, a cow, a tomato farmer, a cheese-expert mouse and a sauce seagull. Every scene is a choice between two options.
- **Scoring system**: each choice is worth a different number of points, and some choices cost you points
- **Four endings** based on your final score, from "Have you even tried?!" to "You are the chosen one!"
- **Persistent leaderboard** of the top 10 chefs, stored in a PostgreSQL database
- **Hand-drawn art, custom font and sound effects**

## 📸 Screenshots

| Main menu | Character select |
|---|---|
| ![Main menu](read_me_images/main_menu.png) | ![Character select](read_me_images/char_sel.png) |

| Gameplay | Gameplay |
|---|---|
| ![Gameplay 1](read_me_images/1.png) | ![Gameplay 2](read_me_images/2.png) |
| ![Gameplay 3](read_me_images/main_menu.png) | ![Gameplay 4](read_me_images/main_menu.png) |

| Endings |
|---|---|
| ![Best ending](read_me_images/best.png) | ![Leaderboard](read_me_images/mid.png) | ![Leaderboard](read_me_images/worse.png)

| Leaderboard |
|---|---|
| ![Best ending](read_me_images/best.png) | ![Leaderboard](docs/screenshots/leaderboard.png) |

## 🎮 How to play

1. Click **Start**, enter a username and pick your chef.
2. In each scene, read what the character says, then choose between two answers.
3. Your choice decides which ingredient you get and how many points it is worth.
4. After the last scene you see your ending and your final score. Your score is saved to the leaderboard.

Replaying with an existing username asks whether to reset that player's score.

## 🛠️ Built with

- **Java**, with Swing for the interface (`CardLayout` to switch between screens)
- **PostgreSQL** with JDBC for the leaderboard (all queries use prepared statements)
- **MVC structure**: `model`, `view` and `controller` packages

```
src/
├── Main.java
├── model/        game logic, scenes, scoring, database access, sound
├── view/         menu, login, game, final and leaderboard screens
├── controller/   game flow and button handling
└── resources/    images, sounds and the Bukhari font
database_setup.sql   creates the leaderboard table
```

## 🚀 Getting started

### Requirements

- **JDK 25**, or JDK 21–24 with `--enable-preview`. `Main.java` uses an unnamed class with a bare `void main()`.
- **PostgreSQL** (the setup file was exported from PostgreSQL 18)
- The [PostgreSQL JDBC driver](https://jdbc.postgresql.org/download/) (a `.jar` file, not included in this repository)

### 1. Set up the database

```bash
createdb burger_quest_db
psql -d burger_quest_db -f database_setup.sql
```

### 2. Add your database credentials

Open `src/model/DatabaseHelper.java` and replace the placeholders:

```java
private static final String URL = "jdbc:postgresql://localhost:5432/burger_quest_db";
private static final String USER = "YOURUSERNAME";
private static final String PASSWORD = "YOURPASSWORD";
```

Do not commit your real password.

### 3. Run the game

**IntelliJ IDEA:** add the PostgreSQL JDBC `.jar` as a library, set the working directory to the project root, and run `Main`.

**Command line:** run these from the project root, because the game loads its assets from `src/resources/`. Replace `postgresql.jar` with the path to your driver. On Windows, use `;` instead of `:` in the classpath.

```bash
# JDK 25
javac -cp postgresql.jar -d out $(find src -name "*.java")
java -cp out:postgresql.jar Main

# JDK 21-24
javac --enable-preview --release 21 -cp postgresql.jar -d out $(find src -name "*.java")
java --enable-preview -cp out:postgresql.jar Main
```

Replace `21` with your JDK version if it differs.

## ⚠️ Known limitations

- Players have no passwords: anyone who types an existing username can reset that player's score.
- Asset paths are relative to the project root, so the game must be launched from there.
- The database runs locally, so each installation has its own leaderboard.

## 🔮 Ideas for the future

- Read the database credentials from environment variables
- Package the game as a runnable `.jar`
- More scenes, more chefs and more endings

## 👥 Credits

<!-- TODO: fill in the team and the sources -->
- **Code and art:** Oana Istrate <!-- add teammates and what each person did -->
- **Sound effects:** <!-- source and license -->
- **Font:** Bukhari <!-- source and license -->

Made as a university project at the Technical University of Cluj-Napoca.

## 📄 License

<!-- TODO: choose a license, e.g. MIT for the code. Mention separately if the artwork is all rights reserved. -->
