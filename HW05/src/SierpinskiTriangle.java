// Phoenix Toon
import java.awt.*;
import javax.swing.*;
public class SierpinskiTriangle extends Canvas {
    private static final int PADDING = 20;
    private static final int MIN_SIDE = 4; // stop when base < 4 px
    public static void main(String[] args) {
        JFrame f = new JFrame("Sierpinski's Triangle");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(900, 900);
        f.add(new SierpinskiTriangle());
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
    public void paint(Graphics g) {
        int w = getWidth() - 2 * PADDING;
        int h = getHeight() - 2 * PADDING;
        if (w <= 0 || h <= 0) return;
        // Fit the largest equilateral triangle into the canvas area.
        int base = (int)Math.min(w, (2.0 / Math.sqrt(3.0)) * h);
        int x = (getWidth() - base) / 2;     // left x of bounding box
        int y = PADDING;                     // top y of bounding box
        int triH = (int)Math.round(base * Math.sqrt(3.0) / 2.0);
        // Draw the outer solid triangle (black)
        g.setColor(Color.BLACK);
        fillTri(g,
            x + base / 2, y,          // top
            x, y + triH,              // left
            x + base, y + triH        // right
        );
        // Carve the inverted holes recursively in white
        g.setColor(Color.WHITE);
        carve(x, y, base, g);
    }
    // Recursively carve the center triangle and repeat on the 3 corner sub-triangles
    private void carve(int x, int y, int base, Graphics g) {
        if (base < MIN_SIDE) return;
        int h = (int)Math.round(base * Math.sqrt(3.0) / 2.0);
        // Midpoints of the big triangle's sides (center inverted triangle)
        int mx1 = x + base / 4, my1 = y + h / 2;     // midpoint of top-left side
        int mx2 = x + base / 2, my2 = y + h;         // midpoint of bottom side
        int mx3 = x + (3 * base) / 4, my3 = y + h / 2; // midpoint of top-right side
        // Punch the center hole
        fillTri(g, mx1, my1, mx2, my2, mx3, my3);
        int sub = base / 2;
        // top
        carve(x + base / 4, y, sub, g);
        // left
        carve(x, y + h / 2, sub, g);
        // right
        carve(x + base / 2, y + h / 2, sub, g);
    }
    private void fillTri(Graphics g, int x1, int y1, int x2, int y2, int x3, int y3) {
        g.fillPolygon(new int[]{x1, x2, x3}, new int[]{y1, y2, y3}, 3);
    }
}