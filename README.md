# 🍔 Burger Quest

A 2D story-driven desktop game written in Java. You play a young chef who has just finished culinary school. The King wants the perfect burger, and to prove yourself you must travel the kingdom, meet seven quirky characters and collect the best ingredients. Choose well and you become a legend. Choose badly and the King will let you know.

## ✨ Features

- **Two playable chefs**, Cleo and Leo, with their own artwork and their own endings
- **Seven story scenes** with a baker, a penguin, a quokka, a cow, a tomato farmer, a cheese-expert mouse and a sauce seagull. Every scene is a choice between two options.
- **Scoring system**: each choice is worth a different number of points, and some choices cost you points
- **Reactions to your choices**: when you give a bad answer, the character in the scene is shown with tears
- **Four endings** based on your final score, from "Have you even tried?!" to "You are the chosen one!"
- **Persistent leaderboard** of the top 10 chefs, stored in a PostgreSQL database
- **Hand-drawn art, custom font and sound effects**

## 📸 Screenshots

<table>
  <tr>
    <td align="center" width="50%"><b>Main menu</b><br><img src="read_me_images/main_menu.png" alt="Main menu"></td>
    <td align="center" width="50%"><b>Character select</b><br><img src="read_me_images/char_sel.png" alt="Character select"></td>
  </tr>
  <tr>
    <td align="center" width="50%"><b>Intro</b><br><img src="read_me_images/intro.png" alt="Intro"></td>
    <td align="center" width="50%"><b>Leaderboard</b><br><img src="read_me_images/lead.png" alt="Leaderboard"></td>
  </tr>
</table>

<table>
  <tr>
    <td align="center" colspan="2"><b>Gameplay</b></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="read_me_images/1.png" alt="Gameplay 1"></td>
    <td align="center" width="50%"><img src="read_me_images/2.png" alt="Gameplay 2"></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="read_me_images/3.png" alt="Gameplay 3"></td>
    <td align="center" width="50%"><img src="read_me_images/4.png" alt="Gameplay 4"></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="read_me_images/6.png" alt="Gameplay 5"></td>
    <td align="center" width="50%"><img src="read_me_images/5.png" alt="Gameplay 6"></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="read_me_images/7.png" alt="Gameplay 7"></td>
    <td align="center" width="50%"><img src="read_me_images/8.png" alt="Gameplay 8"></td>
  </tr>
</table>

<table>
  <tr>
    <td align="center" colspan="3"><b>Endings</b></td>
  </tr>
  <tr>
    <td align="center" width="33%"><img src="read_me_images/best.png" alt="Best ending"><br>Best</td>
    <td align="center" width="33%"><img src="read_me_images/mid.png" alt="Average ending"><br>Average</td>
    <td align="center" width="33%"><img src="read_me_images/worse.png" alt="Worst ending"><br>Worst</td>
  </tr>
</table>

## 🎮 How to play

1. Click **Start**, enter a username and pick your chef.
2. In each scene, read what the character says, then choose between two answers.
3. Your choice decides which ingredient you get and how many points it is worth. Choose badly and the character in the scene starts crying.
4. After the last scene you see your ending and your final score. Your score is saved to the leaderboard.

Replaying with an existing username asks whether to reset that player's score.

## 🛠️ Built with

- **Java**, with Swing for the interface (`CardLayout` to switch between screens)
- **PostgreSQL** with JDBC for the leaderboard (all queries use prepared statements)
- **MVC structure**: `model`, `view` and `controller` packages

```
lib/                 PostgreSQL JDBC driver (.jar)
src/
├── Main.java
├── model/        game logic, scenes, scoring, database access, sound
├── view/         menu, login, game, final and leaderboard screens
├── controller/   game flow and button handling
└── resources/    images, sounds and the Bukhari font
read_me_images/      screenshots used in this README
database_setup.sql   creates the leaderboard table
```

## 🚀 Getting started

### Requirements

- **JDK 25**, or JDK 21–24 with `--enable-preview`. `Main.java` uses an unnamed class with a bare `void main()`.
- **PostgreSQL** (the setup file was exported from PostgreSQL 18)

The PostgreSQL JDBC driver is **already included** in the `lib/` folder, so you don't need to download it. If you prefer a newer version, get it from the [official site](https://jdbc.postgresql.org/download/) and replace the `.jar` in `lib/`.

### 1. Set up the database

```bash
createdb -U postgres burger_quest_db
psql -U postgres -d burger_quest_db -f database_setup.sql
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

**IntelliJ IDEA:** open the project, go to **File → Project Structure → Libraries → + → Java**, select the `.jar` from the `lib/` folder, and run `Main` with the project root as the working directory.

**Command line:** run these from the project root, because the game loads its assets from `src/resources/`. The `lib/*` classpath entry picks up the driver in `lib/`. On Windows, use `;` instead of `:` in the classpath.

```bash
# JDK 25
javac -cp "lib/*" -d out $(find src -name "*.java")
java -cp "out:lib/*" Main

# JDK 21-24
javac --enable-preview --release 21 -cp "lib/*" -d out $(find src -name "*.java")
java --enable-preview -cp "out:lib/*" Main
```

Replace `21` with your JDK version if it differs.

On Windows PowerShell, compile with:

```powershell
javac --enable-preview --release 21 -cp "lib/*" -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java --enable-preview -cp "out;lib/*" Main
```

## ⚠️ Known limitations

- Players have no passwords: anyone who types an existing username can reset that player's score.
- Asset paths are relative to the project root, so the game must be launched from there.
- The database runs locally, so each installation has its own leaderboard.

## 🔮 Ideas for the future

- Read the database credentials from environment variables
- Package the game as a runnable `.jar`
- More scenes, more chefs and more endings

## 👥 Credits

- **Code and art:** Oana Istrate
- **Sound effects:** Web
- **Font:** Bukhari
- **Database driver:** [PostgreSQL JDBC Driver](https://jdbc.postgresql.org/) (BSD-2-Clause license)

Made as a university project at the Technical University of Cluj-Napoca.
