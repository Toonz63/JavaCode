//Phoenix Toon
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;
public class FruitTreeTester {
    private static final String[] VALID_TYPES = {"apple", "orange", "banana", "kiwi", "tomato"};
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);
        LinkedBST<Fruit> tree = new LinkedBST<>();
        System.out.println("Welcome to the fruit tree!");
        System.out.println();
        System.out.println("Please enter a Fruit File Name");
        String filename = in.nextLine().trim();
        System.out.println();
        System.out.println("Populating tree file");
        int good = readFruitFileIntoTree(filename, tree);
        System.out.println("Loaded " + good + " valid fruit(s).");
        System.out.println();
        System.out.println("Printing the in-order traversal");
        tree.printInOrder();
        System.out.println();
        System.out.println("Printing the pre-order traversal");
        tree.printPreorder();
        System.out.println();
        System.out.println("Printing the post-order traversal");
        tree.printPostOrder();
        System.out.println();
        // Demonstrate deletion
        System.out.println("Enter a fruit to delete (Type then Weight)");
        System.out.println("Type options: apple, orange, banana, kiwi, tomato");
        System.out.print("Type: ");
        String t = in.nextLine().trim();
        System.out.print("Weight: ");
        double w = readDouble(in);
        Fruit toDelete = new Fruit(t, w);
        System.out.println();
        System.out.println("Deleting " + toDelete);
        tree.remove(toDelete);
        System.out.println();
        System.out.println("Printing in-order traversal");
        tree.printInOrder();
        in.close();
    }
    // Reads the tab-delimited file into the BST, skipping invalid rows.
    private static int readFruitFileIntoTree(String filename, LinkedBST<Fruit> tree) {
        int count = 0;
        File f = new File(filename);
        try (Scanner sc = new Scanner(f)) {
            sc.useLocale(Locale.US);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                Fruit fr = parseFruitLine(line);
                if (fr != null) {
                    tree.add(fr);
                    count++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not open file: " + filename);
        }
        return count;
    }
    // Parses one "Type \t Weight" line. Returns null if invalid.
    private static Fruit parseFruitLine(String line) {
        if (line == null) return null;
        String trimmed = line.trim();
        if (trimmed.isEmpty()) return null;
        String[] parts = trimmed.split("\\t");
        if (parts.length < 2) return null;
        String type = parts[0].trim();
        String weightStr = parts[1].trim();
        // Validate weight
        double weight;
        try {
            weight = Double.parseDouble(weightStr);
        } catch (NumberFormatException e) {
            return null; // invalid number
        }
        Fruit fr = new Fruit(type, weight);
        if (!isValidType(type) || weight <= 0) 
        	return null;
        return fr;
    }
    private static boolean isValidType(String type) {
        if (type == null) return false;
        String t = type.trim().toLowerCase();
        for (String v : VALID_TYPES) if (v.equals(t)) return true;
        return false;
    }

    private static double readDouble(Scanner in) {
        while (!in.hasNextDouble()) {
            in.nextLine();
            System.out.print("Please enter a numeric weight: ");
        }
        double v = in.nextDouble();
        in.nextLine(); // clear eol
        return v;
    }
}
class Fruit implements Comparable<Fruit> {
    private String type;   // stored lowercase internally
    private double weight;
    // Defaults
    private static final String DEFAULT_TYPE = "apple";
    private static final double DEFAULT_WEIGHT = 1.0;
    public Fruit() {
        this.type = DEFAULT_TYPE;
        this.weight = DEFAULT_WEIGHT;
    }
    public Fruit(String type, double weight) {
        // Assign only if valid; otherwise defaults
        if (isValidType(type)) this.type = type.trim().toLowerCase();
        else this.type = DEFAULT_TYPE;
        if (weight > 0) this.weight = weight;
        else this.weight = DEFAULT_WEIGHT;
    }
    // ---- Accessors
    public String getType() { return type; }        // returns lowercase
    public double getWeight() { return weight; }
    // ---- Mutators (with validation)
    public void setType(String t) {
        if (isValidType(t)) this.type = t.trim().toLowerCase();
        else this.type = DEFAULT_TYPE;
    }
    public void setWeight(double w) {
        if (w > 0) this.weight = w;
        else this.weight = DEFAULT_WEIGHT;
    }
    // ---- Comparable
    @Override
    public int compareTo(Fruit other) {
        if (other == null) return -1;  // per spec
        int byWeight = Double.compare(this.weight, other.weight);
        if (byWeight != 0) return byWeight;
        // tie-break by type (lexicographic)
        return this.type.compareTo(other.type);
    }
    // ---- String form: match example output ("Apple 0.12345")
    @Override
    public String toString() {
        // Capitalize first letter for display like example
        String displayType = type.substring(0,1).toUpperCase() + type.substring(1);
        return displayType + " " + this.weight;
    }
    // ---- Validation
    private boolean isValidType(String t) {
        if (t == null) return false;
        String s = t.trim().toLowerCase();
        return s.equals("apple") || s.equals("orange") || s.equals("banana")
            || s.equals("kiwi")  || s.equals("tomato");
    }
}