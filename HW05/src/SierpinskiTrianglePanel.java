// Phoenix Toon
import javax.swing.*;
import java.awt.*;
class SierpinskiTrianglePanel extends JPanel {
    // Stop condition: when any edge gets smaller than this, we stop
    private static final int MIN_SIZE_PX = 4;
    // Optional padding so the outer triangle isn't glued to the window edges
    private static final int PADDING = 20;
    public SierpinskiTrianglePanel() {
        setBackground(Color.WHITE);
    }
    @Override
    protected void paintComponent(Graphics gRaw) {
        super.paintComponent(gRaw);
        Graphics2D g = (Graphics2D) gRaw;
        // Basic logic checks to avoid runtime issues
        if (g == null || getWidth() <= 0 || getHeight() <= 0) return;
        // Compute the largest equilateral triangle that fits in the panel
        int w = getWidth() - 2 * PADDING;
        int h = getHeight() - 2 * PADDING;
        if (w <= 0 || h <= 0) return;
        // For an equilateral triangle, height = side * sqrt(3)/2
        // Fit by height first, then clamp by width.
        double sideByHeight = (2.0 / Math.sqrt(3.0)) * h;
        double side = Math.min(w, sideByHeight);
        int s = (int) Math.floor(side);
        int triH = (int) Math.round(s * Math.sqrt(3.0) / 2.0);
        // Vertices: top apex and bottom base corners (centered horizontally)
        int cx = getWidth() / 2;
        int ax = cx;             int ay = PADDING;           // top
        int bx = cx - s / 2;     int by = PADDING + triH;    // bottom-left
        int cx2 = cx + s / 2;    int cy2 = PADDING + triH;   // bottom-right
        // 1) Draw the big filled triangle (solid color background of the fractal)
        g.setColor(Color.BLACK);
        fillTriangle(g, ax, ay, bx, by, cx2, cy2);
        // 2) Recursively "carve out" the inverted center triangles in white
        g.setColor(Color.WHITE);
        carve(ax, ay, bx, by, cx2, cy2, g);
    }
    /**
     * Recursively removes the central upside-down triangle and repeats
     * on the three corner sub-triangles, stopping when edges fall below MIN_SIZE_PX.
     */
    private void carve(int ax, int ay, int bx, int by, int cx, int cy, Graphics g) {
        // Midpoints of each side form the inverted center triangle
        int abx = (ax + bx) / 2, aby = (ay + by) / 2;
        int bcx = (bx + cx) / 2, bcy = (by + cy) / 2;
        int cax = (cx + ax) / 2, cay = (cy + ay) / 2;
        // Base case: if the center "hole" is too tiny, stop recursion
        if (edgeTooSmall(abx, aby, bcx, bcy) ||
            edgeTooSmall(bcx, bcy, cax, cay) ||
            edgeTooSmall(cax, cay, abx, aby)) {
            return;
        }
        // Punch the center hole
        fillTriangle(g, abx, aby, bcx, bcy, cax, cay);
        // Recurse on the three corner triangles:
        // (A, AB, CA), (B, BC, AB), (C, CA, BC)
        carve(ax, ay, abx, aby, cax, cay, g);
        carve(bx, by, bcx, bcy, abx, aby, g);
        carve(cx, cy, cax, cay, bcx, bcy, g);
    }
    /** Returns true if the edge between (x1,y1) and (x2,y2) is below the pixel limit. */
    private boolean edgeTooSmall(int x1, int y1, int x2, int y2) {
        // Use squared length to avoid sqrt for speed/robustness
        long dx = (long) x2 - x1;
        long dy = (long) y2 - y1;
        long len2 = dx * dx + dy * dy;
        return len2 < (long) MIN_SIZE_PX * MIN_SIZE_PX;
    }
    /** Utility: draw a filled triangle with the given 3 vertices. */
    private void fillTriangle(Graphics g, int x1, int y1, int x2, int y2, int x3, int y3) {
        // Minimal validity checks to avoid bad Graphics calls
        if (g == null) return;
        int[] xs = { x1, x2, x3 };
        int[] ys = { y1, y2, y3 };
        g.fillPolygon(xs, ys, 3);
    }
}