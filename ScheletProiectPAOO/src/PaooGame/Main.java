package PaooGame;
import java.sql.*;
import PaooGame.GameWindow.GameWindow;

public class Main
{
        public static void ADDScoreDataBASE(int SC) throws SQLException {
        Connection c = null;
        Statement stmt = null;
        //PreparedStatement stmt = null;
        try {
            Class.forName("org.sqlite.JDBC");
            c = DriverManager.getConnection("jdbc:sqlite:JocPAOO.db");
            stmt = c.createStatement();
            c.setAutoCommit(false);
//            String sql = null;
//            if (sql==null) {
//                sql = "CREATE TABLE SCORE " +
//                        "(HIGHSCORE INT NOT NULL)";
//            }
            //stmt.execute(sql);
            String sql = "INSERT INTO SCORE (HIGHSCORE) " + "VALUES (" + SC + ");";
            //stmt.setInt(, score);
            stmt.executeUpdate(sql);
            ResultSet rs = stmt.executeQuery("SELECT * FROM SCORE;");
            int id = 0;
            while (rs.next()) {
                id = rs.getInt("highscore");
            }
            System.out.println("Last score = " + id);
            rs.close();
            stmt.close();
            c.commit();
            c.close();
        } catch ( Exception e ) {
            System.err.println( e.getClass().getName() + ": " + e.getMessage());
            System.exit(0);
        }
        System.out.println("Records created successfully");
    }
    public static void main(String[] args) throws SQLException {
        Game paooGame = new Game("PaooGame", 800, 600);
        paooGame.StartGame();
        if(paooGame.st==State.LOST)
        {
            paooGame.StopGame();
        }

    }
}
