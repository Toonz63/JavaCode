// Phoenix Toon
import java.io.*;
import java.nio.file.*;
import java.util.Scanner;
public class FileIOSolutions {
	public static void pastTense(String readFile, String writeFile) {
		try (Scanner in = new Scanner(new File(readFile));
			PrintWriter out = new PrintWriter(new File(writeFile))) {
	        in.useDelimiter("\\s+");
	        while (in.hasNext()) {
	        	String word = in.next();
	        	if (word.equalsIgnoreCase("is")) {
	        		word = "was";
	        	}   	
	        	System.out.println(word);
	        	out.println(word);
	        }
		} catch (IOException e) {
			System.out.println("Error in pastTense: " + e.getMessage());
		}
	}
	public static double totalTubeVolume(String fileName) {
		double total = 0.0;

        try (BufferedReader br = Files.newBufferedReader(Paths.get(fileName))) {
        	String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) continue;
                String[] parts = trimmed.split("\\t+");
                if (parts.length >= 3) {
                    try {
                        double radius = Double.parseDouble(parts[1].trim());
                        double height = Double.parseDouble(parts[2].trim());
                        total += Math.PI * radius * radius * height;
                    } catch (NumberFormatException nf) {
                        continue;
                    }
                    continue;
                }
                String[] bySpace = trimmed.split("\\s+");
                if (bySpace.length >= 3) {
                    try {
                        double radius = Double.parseDouble(bySpace[bySpace.length - 2]);
                        double height = Double.parseDouble(bySpace[bySpace.length - 1]);
                        total += Math.PI * radius * radius * height;
                    } catch (NumberFormatException nf) {
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading tubes file: " + e.getMessage());
        }
        return total;
    }
}