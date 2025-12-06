// PT - Phoenix Toon
abstract class Shape implements Comparable<Shape> {
    // Order constants for tie-breaking
    protected abstract int typeOrder();            // Circle=0, Rectangle=1, RightTriangle=2
    public abstract double area();
    public abstract String typeName();             // "Circle", "Rectangle", "Right Triangle"
    public abstract String toFileLine();           // TAB-delimited for writing
    @Override public String toString() { return typeStringWithArea(); }
    private String typeStringWithArea() { return typeSpecificString() + " Area: " + area(); }
    protected abstract String typeSpecificString();
    @Override
    public int compareTo(Shape other) {
        int byArea = Double.compare(this.area(), other.area());
        if (byArea != 0) return byArea;
        int byType = Integer.compare(this.typeOrder(), other.typeOrder());
        if (byType != 0) return byType;
        // Same area + same type => treat as equal (disallow duplicates)
        return 0;
    }
    // Factory from a single input line (TAB-delimited). Returns null on invalid.
    public static Shape fromFileLine(String line) {
        if (line == null || line.trim().isEmpty()) return null;
        String[] parts = line.split("\\t");
        if (parts.length == 0) return null;
        String kind = parts[0].trim().toLowerCase();
        try {
            if (kind.equals("circle")) {
                if (parts.length < 2) return null;
                double r = Double.parseDouble(parts[1]);
                return new Circle(r);
            } else if (kind.equals("rectangle")) {
                if (parts.length < 3) return null;
                double L = Double.parseDouble(parts[1]);
                double W = Double.parseDouble(parts[2]);
                return new Rectangle(L, W);
            } else if (kind.equals("right triangle") || kind.equals("righttriangle")) {
                if (parts.length < 3) return null;
                double b = Double.parseDouble(parts[1]);
                double h = Double.parseDouble(parts[2]);
                return new RightTriangle(b, h);
            } else {
                // unknown kind (e.g., "Rombus") => ignore
                return null;
            }
        } catch (NumberFormatException nfe) {
            return null;
        }
    }
}
//Circle
class Circle extends Shape {
    private final double radius;
    public Circle(double r) { this.radius = r; }
    @Override public double area() { return Math.PI * radius * radius; }
    @Override protected int typeOrder() { return 0; }
    @Override public String typeName() { return "Circle"; }
    @Override protected String typeSpecificString() {
        return "Circle Radius: " + radius;
    }
    @Override public String toFileLine() { return "Circle\t" + radius; }
}
//Rectangle
class Rectangle extends Shape {
    private final double length, width;
    public Rectangle(double L, double W) { this.length = L; this.width = W; }
    @Override public double area() { return length * width; }
    @Override protected int typeOrder() { return 1; }
    @Override public String typeName() { return "Rectangle"; }
    @Override protected String typeSpecificString() {
        return "Rectangle Length: " + length + "  Width: " + width;
    }
    @Override public String toFileLine() { return "Rectangle\t" + length + "\t" + width; }
}
//Right Triangle
class RightTriangle extends Shape {
    private final double base, height;
    public RightTriangle(double b, double h) { this.base = b; this.height = h; }
    @Override public double area() { return 0.5 * base * height; }
    @Override protected int typeOrder() { return 2; }
    @Override public String typeName() { return "Right Triangle"; }
    @Override protected String typeSpecificString() {
        return "Right Triangle Base: " + base + " Height: " + height;
    }
    @Override public String toFileLine() { return "Right Triangle\t" + base + "\t" + height; }
}