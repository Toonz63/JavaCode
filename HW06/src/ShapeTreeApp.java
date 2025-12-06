//Phoenix Toon
import java.util.Locale;
import java.util.Scanner;
public class ShapeTreeApp {
    private static final LinkedBST<Shape> tree = new LinkedBST<>();
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US); // treat '.' as decimal point
        System.out.println("Welcome to the Shape Tree!");
        int choice;
        do {
            printMenu();
            choice = readInt(in);
            switch (choice) {
                case 1 -> doReadFile(in);
                case 2 -> doTraversal(in);
                case 3 -> doAdd(in);
                case 4 -> doRemove(in);
                case 5 -> doSearch(in);
                case 6 -> doMax();
                case 7 -> doRemoveGreaterThan(in);
                case 8 -> doWriteFile(in);
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        in.close();
    }
    private static void printMenu() {
        System.out.println();
        System.out.println("Enter 1. To Read a Shape Tree from a File.");
        System.out.println("Enter 2. To Print a Tree Traversal to the Console");
        System.out.println("Enter 3. To Add a Shape.");
        System.out.println("Enter 4. To Remove a Shape.");
        System.out.println("Enter 5. To Search for a Shape.");
        System.out.println("Enter 6. To Find the Shape with the Max Area.");
        System.out.println("Enter 7. To Remove All Shapes Greater than an Area.");
        System.out.println("Enter 8. To Print Shape Tree to File.");
        System.out.println("Enter 0. To Quit.");
    }
    // ---------- Menu actions ----------
    private static void doReadFile(Scanner in) {
        System.out.println("Enter the file's name");
        String name = readLine(in);
        ShapeIO.readIntoBST(name, tree);
        System.out.println("Printing after Reading In-Order");
        tree.printInOrder();
    }
    private static void doTraversal(Scanner in) {
        System.out.println("Which traversal?");
        System.out.println("Enter 1. For Pre-order.");
        System.out.println("Enter 2. For In-order");
        System.out.println("Enter 3. For Post-order");
        int t = readInt(in);
        switch (t) {
            case 1 -> tree.printPreOrder();
            case 2 -> tree.printInOrder();
            case 3 -> tree.printPostOrder();
            default -> System.out.println("Invalid traversal.");
        }
    }
    private static void doAdd(Scanner in) {
        Shape s = promptForShapeToAdd(in);
        if (s == null) {
            System.out.println("Invalid shape input.");
            return;
        }
        tree.add(s);
    }
    private static void doRemove(Scanner in) {
        Shape key = promptForExactShape(in, "remove");
        if (key == null) { System.out.println("Invalid input."); return; }
        tree.remove(key);
    }
    private static void doSearch(Scanner in) {
        Shape key = promptForExactShape(in, "Search");
        if (key == null) { System.out.println("Invalid input."); return; }
        boolean found = tree.search(key);
        System.out.println("Was the shape in the tree? " + found);
    }
    private static void doMax() {
        Shape m = tree.max();
        if (m == null) System.out.println("Tree is empty.");
        else System.out.println("The shape with the max area " + m);
    }
    private static void doRemoveGreaterThan(Scanner in) {
        System.out.println("Enter the maximum area");
        double a = readDouble(in);
        // Build a key of the largest possible type with exactly that area for comparison:
        // Using Circle for pivot is fine; compareTo uses area first.
        Shape pivot = ShapeKey.circle(Math.sqrt(a / Math.PI));
        tree.removeGreaterThan(pivot);
    }
    private static void doWriteFile(Scanner in) {
        System.out.println("Enter the file's name");
        String name = readLine(in);
        ShapeIO.writeBST(name, tree);
    }
    private static Shape promptForShapeToAdd(Scanner in) {
        System.out.println("Enter the type of shape to add");
        String kind = readLine(in).trim().toLowerCase();
        if (kind.equals("circle")) {
            System.out.println("Enter the radius");
            double r = readDouble(in);
            return new Circle(r);
        } else if (kind.equals("rectangle")) {
            System.out.println("Enter the length followed by the width");
            double L = readDouble(in);
            double W = readDouble(in);
            return new Rectangle(L, W);
        } else if (kind.equals("right triangle") || kind.equals("righttriangle") || kind.equals("triangle")) {
            System.out.println("Enter the base followed by the height");
            double b = readDouble(in);
            double h = readDouble(in);
            return new RightTriangle(b, h);
        } else {
            return null;
        }
    }
    // For remove/search we construct a key that compares by area+type exactly as stored.
    private static Shape promptForExactShape(Scanner in, String actionWord) {
        System.out.println("Enter the type of shape to " + actionWord);
        String kind = readLine(in).trim().toLowerCase();
        if (kind.equals("circle")) {
            System.out.println("Enter the radius");
            double r = readDouble(in);
            return ShapeKey.circle(r);
        } else if (kind.equals("rectangle")) {
            System.out.println("Enter the length followed by the width");
            double L = readDouble(in);
            double W = readDouble(in);
            return ShapeKey.rectangle(L, W);
        } else if (kind.equals("right triangle") || kind.equals("righttriangle") || kind.equals("triangle")) {
            System.out.println("Enter the base followed by the height");
            double b = readDouble(in);
            double h = readDouble(in);
            return ShapeKey.rightTriangle(b, h);
        } else {
            return null;
        }
    }
    private static int readInt(Scanner in) {
        while (!in.hasNextInt()) { in.nextLine(); return -1; }
        int v = in.nextInt(); in.nextLine(); return v;
    }
    private static double readDouble(Scanner in) {
        while (!in.hasNextDouble()) { in.nextLine(); System.out.println("Please enter a number:"); }
        double v = in.nextDouble(); in.nextLine(); return v;
    }
    private static String readLine(Scanner in) {
        String s = in.nextLine();
        while (s != null && s.isEmpty() && !in.hasNextLine()) break;
        return s;
    }
}