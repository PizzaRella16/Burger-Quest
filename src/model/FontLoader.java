package model;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;

public class FontLoader {

    public static Font loadBukhari(float size){
        try{
            InputStream is = FontLoader.class.getClassLoader().getResourceAsStream("resources/Bukhari.ttf");
            if (is == null){
                System.out.println("File not found");
                return new Font("Arial", Font.BOLD, (int)size);
            }

            Font customFont = Font.createFont(Font.TRUETYPE_FONT, is);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);

            return customFont.deriveFont(size);
        } catch(Exception e){
            e.printStackTrace();
            return new Font("Arial", Font.BOLD, (int)size);
        }
    }
}
