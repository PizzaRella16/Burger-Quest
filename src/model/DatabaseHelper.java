package model;
import java.sql.*;
import java.util.ArrayList;

public class DatabaseHelper {
    private static final String URL = "jdbc:postgresql://localhost:5432/burger_quest_db";
    private static final String USER = "YOURUSERNAME";
    private static final String PASSWORD = "YOURPASSWORD";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    //check if player exists
    public boolean playerExists(String name) {
        String sql = "SELECT player_name FROM players WHERE player_name =?";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();       //if yes => return true
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;           //if no => return false
        }
    }

    //create new player
    public void createPlayer(String name, String chef) {
        String sql = "INSERT INTO players (player_name, score, character) VALUES (?, 0, ?)";
        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, chef);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    //update player (reset the score)
    public void resetPlayer(String name, String chef) {
        String sql = "UPDATE players SET score = 0, character = ? WHERE player_name = ?";
        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, chef);
            pstmt.setString(2, name);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    //show 10 top players
    public ArrayList<String[]> showPlayer () {
        ArrayList<String[]> data = new ArrayList<>();

        String sql = "SELECT player_name, score FROM players ORDER BY score DESC LIMIT 10";
        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while(rs.next()){
                String name = rs.getString("player_name");
                String score = rs.getString("score");
                data.add(new String[]{name, score});
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return data;
    }
    //update score
    public void updateScore(String name, int score) {
        String sql = "UPDATE players SET score = ? WHERE player_name = ?";
        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, score);
            pstmt.setString(2, name);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    //show logs

}

/*
*   I use this to connect to a database, where I store player names and their score.
*   Here, I can check if a player exists, I can create a new player or update an existing one,
*   depending on what the user selects at login page
* */