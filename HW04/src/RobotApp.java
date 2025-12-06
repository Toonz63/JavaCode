// Phoenix Toon
// FRONT END
import java.util.Scanner;
public class RobotApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("Welcome to the Robot Simulator");
                System.out.println();
                System.out.println("Enter file for the Board");
                String boardFile = readLine(sc);
                System.out.println("Enter file for the Robot Commands");
                String cmdFile = readLine(sc);
                try {
                    // Run one full simulation; back end prints the board/steps/CRASH
                    RobotEngine.runSimulation(boardFile, cmdFile, System.out);
                } catch (Exception ex) {
                    System.out.println("Error: " + ex.getMessage());
                    System.out.println("Please verify your filenames and formats, then try again.");
                    System.out.println();
                }
                System.out.println("Quit? Enter \"true\" to quit or hit enter to run another simulation");
                String ans = readLine(sc);
                if (ans != null && ans.trim().equalsIgnoreCase("true")) 
                	break;
            }
        }
    }
    private static String readLine(Scanner sc) {
        return sc.hasNextLine() ? sc.nextLine() : null;
    }
}