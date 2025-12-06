// Phoenix Toon
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class VideoGameDatabase {
	private static final Scanner IN = new Scanner(System.in);
	private static GenericLinkedList<Game> allGames = new GenericLinkedList<>();
    private static GenericLinkedList<Game> lastResults = new GenericLinkedList<>();
    public static void main(String[] args) {
        System.out.println("Welcome to the Video Game Database!\n");
        boolean keepRunning = true;
        while (keepRunning) {
            printMenu();
            int choice = readInt("Enter choice: ", 0, 4);
            switch (choice) {
                case 1: doLoad(); break;
                case 2: doSearch(); break;
                case 3: doPrintToConsole(); break;
                case 4: doPrintToFile(); break;
                case 0: keepRunning = false; break;
            }
            System.out.println();
        }
        System.out.println("Goodbye!");
        IN.close();
    }
    private static void printMenu() {
        System.out.println("Enter 1 to load the video game database");
        System.out.println("Enter 2 to search the database");
        System.out.println("Enter 3 to print current results to the console");
        System.out.println("Enter 4 to print current results to file");
        System.out.println("Enter 0 to quit");
    }
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String s = IN.nextLine().trim();
            try {
                int n = Integer.parseInt(s);
                if (n < min || n > max) throw new NumberFormatException();
                return n;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer between " + min + " and " + max + ".");
            }
        }
    }
    private static String readLine(String prompt) {
        System.out.println(prompt);
        return IN.nextLine();
    }
    private static boolean readBoolean(String prompt) {
        while (true) {
            System.out.println(prompt + " (true/false)");
            String s = IN.nextLine().trim().toLowerCase();
            if (s.equals("true")) return true;
            if (s.equals("false")) return false;
            System.out.println("Please enter exactly 'true' or 'false'.");
        }
    }
    // 1) Load file into the master list (replaces any previously loaded data)
    private static void doLoad() {
        String filename = readLine("Enter the file name");
        GenericLinkedList<Game> loaded = new GenericLinkedList<>();
        int accepted = 0, rejected = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine();
            while (line != null) {
                Game g = Game.parseLine(line);
                if (g != null) {
                    loaded.addLast(g);
                    accepted++;
                } else {
                    rejected++;
                }
                line = br.readLine();
            }
            allGames = loaded;          // replace previous data
            lastResults.clear();        // clear previous search results
            System.out.println("Loaded " + accepted + " games. Ignored " + rejected + " malformed line(s).");
        } catch (IOException e) {
            System.out.println("Error: Could not read file '" + filename + "'. (" + e.getMessage() + ")");
        }
    }
    // 2) Search with case-insensitive partial matches and "*" wildcards
    private static void doSearch() {
        if (allGames.isEmpty()) {
            System.out.println("No data loaded. Please load a database first.");
            return;
        }
        String titleQ = readLine("Enter the name of the game or '*' for all").trim();
        String consoleQ = readLine("Enter the name of the console or '*' for all").trim();
        // normalize without reassigning captured vars later
        final String titleQf   = (titleQ.isEmpty()   ? "*" : titleQ);
        final String consoleQf = (consoleQ.isEmpty() ? "*" : consoleQ);
        lastResults = allGames.filter(g -> g.matches(titleQf, consoleQf));
        if (lastResults.isEmpty()) {
            System.out.println("(No matches found.)");
        } else {
            lastResults.forEach(g -> System.out.println(g.toString()));
        }
    }
    // 3) Print current results to console
    private static void doPrintToConsole() {
        if (lastResults.isEmpty()) {
            System.out.println("(There are no current results. Perform a search first.)");
            return;
        }
        lastResults.forEach(g -> System.out.println(g.toString()));
    }
    // 4) Print current results to file (append or overwrite)
    private static void doPrintToFile() {
        if (lastResults.isEmpty()) {
            System.out.println("(There are no current results. Perform a search first.)");
            return;
        }
        String filename = readLine("Enter the file name").trim();
        boolean append = readBoolean("Would you like to append?");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename, append))) {
            lastResults.forEach(g -> {
                try {
                    bw.write(g.toString());
                    bw.newLine();
                } catch (IOException e) {
                    // handle after the loop by throwing a runtime exception
                    throw new RuntimeException(e);
                }
            });
            System.out.println("Wrote " + lastResults.size() + " line(s) to '" + filename + "'" + (append ? " (appended)." : " (overwritten)."));
        } catch (RuntimeException re) {
            System.out.println("I/O error while writing: " + re.getCause().getMessage());
        } catch (IOException e) {
            System.out.println("I/O error while writing: " + e.getMessage());
        }
    }
}