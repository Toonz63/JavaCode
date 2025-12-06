// Phoenix Toon
import javax.swing.*;
import java.awt.*;
public class SierpinskiTriangleApp {
    public static void main(String[] args) {
        if (!GraphicsEnvironment.isHeadless()) {
            SwingUtilities.invokeLater(() -> {
                JFrame f = new JFrame("Sierpinski's Triangle");
                f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                f.setSize(900, 900);
                // Add the drawing panel
                f.add(new SierpinskiTrianglePanel());
                f.setLocationRelativeTo(null);
                f.setVisible(true);
            });
        } else {
            System.err.println("Cannot create a GUI in headless mode.");
        }
    }
}