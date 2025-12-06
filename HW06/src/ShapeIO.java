//Phoenix Toon
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
public class ShapeIO {
    // Read shapes from file and add to the provided BST (ignore bad lines/kinds).
    public static void readIntoBST(String filename, LinkedBST<Shape> bst) {
        File f = new File(filename);
        try (Scanner sc = new Scanner(f)) {
            // Read line-by-line to honor the exact tab format
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                Shape s = Shape.fromFileLine(line);
                if (s != null) bst.add(s);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not open file: " + filename);
        }
    }
    // Write BST to file using in-order traversal in the specified TAB format.
    public static void writeBST(String filename, LinkedBST<Shape> bst) {
        File f = new File(filename);
        try (PrintWriter out = new PrintWriter(f)) {
            bst.forEachInOrder(shape -> out.println(shape.toFileLine()));
            System.out.println("Wrote shapes to " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("Could not write file: " + filename);
        }
    }
}