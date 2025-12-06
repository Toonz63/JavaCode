//Phoenix Toon
final class ShapeKey extends Shape {
    private final double area;
    private final int order;
    private final String typeName;
    private ShapeKey(double area, int order, String typeName) {
        this.area = area; this.order = order; this.typeName = typeName;
    }
    public static ShapeKey circle(double r)           { return new ShapeKey(Math.PI * r * r, 0, "Circle"); }
    public static ShapeKey rectangle(double L, double W){ return new ShapeKey(L * W, 1, "Rectangle"); }
    public static ShapeKey rightTriangle(double b, double h){
        return new ShapeKey(0.5 * b * h, 2, "Right Triangle");
    }
    @Override public double area() { return area; }
    @Override protected int typeOrder() { return order; }
    @Override public String typeName() { return typeName; }
    @Override protected String typeSpecificString() { return typeName + " (key)"; }
    @Override public String toFileLine() { return ""; }
}