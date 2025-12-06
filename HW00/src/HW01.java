// Phoenix Toon
import java.util.Random;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
public class HW01 {
    private static final String PRICE_FILE = "prizelist.txt";  // project directory
    private static final int MAX_ITEMS = 512;              	   // cap array
    private static final int ROUND_COUNT = 5;                  // 5 prizes
    private static final int WIN_WINDOW = 1300;
    private static final String[] NAMES = new String[MAX_ITEMS];
    private static final int[] PRICES = new int[MAX_ITEMS];
    private static int itemCount = 0;
	public static void main(String[] args) {
		if (!loadPrizeFile(PRICE_FILE)) {
			 System.out.println("Could not load '" + PRICE_FILE);
	         return;
		}
		if (itemCount < ROUND_COUNT) {
	            System.out.println("Not enough prizes in the file");
	            return;
	    }
		Scanner in = new Scanner(System.in);
	    Random rng = new Random();
	    boolean keepRunning = true;
	    System.out.println("Welcome to the showcase show down!");
	    while (keepRunning) {
	    	int[] idx = makeIndexArray(itemCount);// 1) pick 5 unique indices via Fisher–Yates on an index array (arrays only)
	        shuffle(idx, rng);
	        int[] pick = new int[ROUND_COUNT];
	        for (int i = 0; i < ROUND_COUNT; i++) pick[i] = idx[i];
	        int sum = 0;// 2) show prizes and compute sum
	        System.out.println("Your prizes are:");
	        for (int i = 0; i < ROUND_COUNT; i++) {
	        	System.out.println(NAMES[pick[i]]);
	            sum += PRICES[pick[i]];
	         }
	        System.out.println("You must guess the total cost of the prizes without going over "
	        		+ "and within $" + WIN_WINDOW + " of its actual price");
	        System.out.print("Enter your guess: ");
	        Integer guess = readInt(in);// 3) read guess (simple numeric validation)
	        if (guess == null) {
	        	System.out.println("Invalid input. Treating as 0.");
	            guess = 0;
	        }
	            // 4) tell result
	        System.out.printf("The actual cost was "+ sum);
	        if (guess <= sum && guess >= sum - WIN_WINDOW) {
	        	System.out.println("You win!!!");
	        } else if (guess > sum) {
	            System.out.println("Your guess was over. You lose");
	        } else {
	            System.out.println("Your guess was close, but not close enough. You lose.");
	        }
	         // 5) play again?
	        System.out.print("Would you like to quit? Enter \"yes\" to quit: ");
	        String line = in.nextLine().trim().toLowerCase();
	        keepRunning = !line.equals("yes");
	        if (!keepRunning) System.out.println("Goodbye!");
	        System.out.println();
	    }
	    in.close();
	}
	private static boolean loadPrizeFile(String fileName) {
		Path p = Paths.get(fileName);
	    if (!Files.exists(p)) return false;
	    try (BufferedReader br = Files.newBufferedReader(p)) {
	    	String line;
	    	while ((line = br.readLine()) != null && itemCount < MAX_ITEMS) {
	    		line = line.trim();
	            if (line.isEmpty()) continue;
	            String name = null;
	            String priceStr = null;// Preferred: tab-separated "name \t price"
	            int tab = line.lastIndexOf('\t');
	            if (tab >= 0) {
	            	name = line.substring(0, tab).trim();
	                priceStr = line.substring(tab + 1).trim();
	            } else {// Fallback: last whitespace-delimited token is the price
	            	int lastSpace = lastWhitespaceBeforeDigits(line);
	                if (lastSpace > 0 && lastSpace < line.length() - 1) {
	                	name = line.substring(0, lastSpace).trim();
	                    priceStr = line.substring(lastSpace + 1).trim();
	                    }
	            }// Validate and store
	            if (name != null && !name.isEmpty()) {
	            	try {
	            		int price = Integer.parseInt(priceStr);
	            		if (price > 0) { // simple sanity check
	            			NAMES[itemCount] = name;
	            			PRICES[itemCount] = price;
	            			itemCount++;
	            		}
	            	} catch (Exception ignored) {// bad line: ignore and continue
	                }
	            }
	        }
	        return true;
	    } catch (IOException e) {
	        return false;
	    }
	}// Finds the split where the final token is an integer price.
    private static int lastWhitespaceBeforeDigits(String s) {
        int i = s.length() - 1;// walk backward to find the start of the last number
        while (i >= 0 && Character.isWhitespace(s.charAt(i))) i--;
        int end = i;
        while (i >= 0 && Character.isDigit(s.charAt(i))) i--;
        if (end >= 0 && i >= 0 && end >= i + 1) {
            return i; // whitespace position before digits
        }
        return -1;
    }
    private static int[] makeIndexArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i;
        return a;
    }
    private static void shuffle(int[] a, Random rng) {
        for (int i = a.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int t = a[i]; a[i] = a[j]; a[j] = t;
        }
    }
    private static Integer readInt(Scanner in) {
        String s = in.nextLine().trim();
        try { return Integer.parseInt(s); }
        catch (Exception e) { return null; }
    }
}