import java.util.Scanner;
public class SortingVariousWordsByVariousProperties {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Vector Math Console App");
		System.out.println("by Phoenix Toon");
		System.out.println();
		boolean keepRunning = true;
		while (keepRunning) {
			printMenu();
			int choice = readInt(in, "Choose an option (1-4): ", 1, 4);
			switch (choice) {
				case 1: // Add two vectors
					doAdd(in);
					break;
				case 2: // Subtract two vectors
					doSubtract(in);
					break;
				case 3: // Magnitude of a vector
					doMagnitude(in);
					break;
				case 4: // Quit
					keepRunning = false;
					System.out.println("Goodbye!");
					break;
			}
			System.out.println();
		}
		in.close();
	}
	private static void printMenu() {
		System.out.println("1) Add two vectors");
		System.out.println("2) Subtract two vectors");
		System.out.println("3) Magnitude of a vector");
		System.out.println("4) Exit");
		System.out.println();
	}
	private static void doAdd(Scanner in) {
		System.out.println("\n[Vector Addition]");
		int size = readVectorSize(in);
		double[] a = readVector(in, "A", size);
		double[] b = readVector(in, "B", size);
		double[] c = add(a, b);
		System.out.print("A + B = ");
		printVector(c);
	}
	private static void doSubtract(Scanner in) {
		System.out.println("\n[Vector Subtraction]");
		int size = readVectorSize(in);
		double[] a = readVector(in, "A", size);
		double[] b = readVector(in, "B", size);
		double[] c = subtract(a, b);
		System.out.print("A - B = ");
		printVector(c);
	}
	private static void doMagnitude(Scanner in) {
		System.out.println("\n[Vector Magnitude]");
		int size = readVectorSize(in);
		double[] v = readVector(in, "V", size);
		double mag = magnitude(v);
		System.out.printf("|V| = %.4f\n", mag);
	}
	private static int readVectorSize(Scanner in) {
		int n = readInt(in, "Enter vector size (>= 1): ", 1, Integer.MAX_VALUE);
		return n;
	}
	private static double[] readVector(Scanner in, String name, int size) {
		double[] v = new double[size];
		System.out.println("Enter components for Vector " + name + ":");
		for (int i = 0; i < size; i++) {
			v[i] = readDouble(in, String.format(" %s[%d] = ", name, i));
		}
		System.out.print(name + " = ");
		printVector(v);
		return v;
	}
	private static int readInt(Scanner in, String prompt, int min, int max) {
		while (true) {
			System.out.print(prompt);
			String line = in.nextLine().trim();
			try {
				int val = Integer.parseInt(line);
				if (val < min || val > max) {
					System.out.printf(" Error: enter an integer between %d and %d.%n", min, max);
					continue;
				}
				return val;
			} catch (NumberFormatException e) {
				System.out.println(" Error: please enter a valid integer.");
			}
		}
	}
	private static double readDouble(Scanner in, String prompt) {
		while (true) {
			System.out.print(prompt);
			String line = in.nextLine().trim();
			try {
				return Double.parseDouble(line);
			} catch (NumberFormatException e) {
				System.out.println(" Error: please enter a valid decimal number (e.g., 3.5 or -2).\n");
			}
		}
	}
	private static double[] add(double[] a, double[] b) {
		if (a.length != b.length) {
			System.out.println("Warning: vector sizes differ; cannot add. Returning empty result.");
			return new double[0];
		}
		double[] c = new double[a.length];
		for (int i = 0; i < a.length; i++) {
			c[i] = a[i] + b[i];
		}
		return c;
	}
	private static double[] subtract(double[] a, double[] b) {
		if (a.length != b.length) {
			System.out.println("Warning: vector sizes differ; cannot subtract. Returning empty result.");
			return new double[0];
		}
		double[] c = new double[a.length];
		for (int i = 0; i < a.length; i++) {
			c[i] = a[i] - b[i];
		}
		return c;
	}
	private static double magnitude(double[] v) {
		double sumSquares = 0.0;
		for (int i = 0; i < v.length; i++) {
			sumSquares += v[i] * v[i];
		}
		return Math.sqrt(sumSquares);
	}
	private static void printVector(double[] v) {
		System.out.print("(");
		for (int i = 0; i < v.length; i++) {
			System.out.print(v[i]);
			if (i < v.length - 1) System.out.print(", ");
		}
		System.out.println(")");
		}
	}

