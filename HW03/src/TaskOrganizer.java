// Phoenix Toon
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.File;
public class TaskOrganizer {
    private static final int MAX_PRIORITY = 4;
    private GenLL<Task>[] organizedTasks = (GenLL<Task>[]) new GenLL[5];
    public TaskOrganizer() {
        for (int i = 0; i < organizedTasks.length; i++)
            organizedTasks[i] = new GenLL<Task>();
    }
    public boolean addTask(String action, int priority) {
        if (!validPriority(priority) || action == null || action.trim().isEmpty())
            return false;
        Task t = new Task(action, priority);
        if (organizedTasks[priority].contains(t)) return false; // duplicate
        organizedTasks[priority].add(t);
        return true;
    }
    public boolean removeTask(String action, int priority) {
        if (!validPriority(priority) || action == null || action.trim().isEmpty())
            return false;
        Task t = new Task(action, priority);
        return organizedTasks[priority].remove(t);
    }
    public void printAll() {
        for (int p = 0; p <= MAX_PRIORITY; p++) {
            organizedTasks[p].forEach(task -> System.out.println(task));
        }
    }
    public boolean writeToFile(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) return false;
        try (PrintWriter out = new PrintWriter(fileName)) {
            for (int p = 0; p <= MAX_PRIORITY; p++) {
                organizedTasks[p].forEach(task ->
                    out.println(task.getPriority() + "\t" + task.getAction())
                );
            }
            return true;
        } catch (Exception e) {
            System.out.println("Error writing file: " + e.getMessage());
            return false;
        }
    }
    public boolean readFromFile(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) return false;
        GenLL<Task>[] temp = (GenLL<Task>[]) new GenLL[5];
        for (int i = 0; i < temp.length; i++) temp[i] = new GenLL<Task>();
        try (Scanner fin = new Scanner(new File(fileName))) {
            int loaded = 0;
            while (fin.hasNextLine()) {
                String line = fin.nextLine();
                if (line == null) continue;
                String trimmed = line.trim();
                if (trimmed.isEmpty()) continue;
                String[] parts = trimmed.split("\\t");
                if (parts.length != 2) continue;
                String priStr = parts[0].trim();
                String action = parts[1].trim();
                int pri;
                try { pri = Integer.parseInt(priStr); }
                catch (NumberFormatException nfe) { continue; }
                if (!validPriority(pri)) continue;
                if (action.isEmpty()) continue;
                Task t = new Task(action, pri);
                if (!temp[pri].contains(t)) { temp[pri].add(t); loaded++; }
            }
            for (int i = 0; i < organizedTasks.length; i++) organizedTasks[i].clear();// Replace current data
            for (int i = 0; i < organizedTasks.length; i++) {
                final int idx = i; // effectively-final for lambda capture
                temp[i].forEach(task -> organizedTasks[idx].add(task));
            }
            System.out.println("Loaded " + loaded + " tasks from '" + fileName + "'.");
            return true;
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
            return false;
        }
    }
    private static boolean validPriority(int p) { return p >= 0 && p <= MAX_PRIORITY; }
    private static int readIntInRange(Scanner in, String prompt, int min, int max) {
        while (true) {
            System.out.println(prompt);
            String line = in.nextLine();
            try {
                int v = Integer.parseInt(line.trim());
                if (v < min || v > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                } else {
                    return v;
                }
            } catch (NumberFormatException nfe) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
    private static String readNonEmpty(Scanner in, String prompt) {
        while (true) {
            System.out.println(prompt);
            String s = in.nextLine();
            if (s != null && !s.trim().isEmpty()) return s.trim();
            System.out.println("Please enter a non-empty value.");
        }
    }
    private static void printMenu() {
        System.out.println();
        System.out.println("Enter 1. To Add a Task");
        System.out.println("Enter 2. To Remove a Task");
        System.out.println("Enter 3. To Print Tasks To Console");
        System.out.println("Enter 4. To Read from a Task File");
        System.out.println("Enter 5. To Write to a Task File");
        System.out.println("Enter 9. To Quit");
    }
    public static void main(String[] args) {
        System.out.println("Welcome to the Task Organizer!");
        TaskOrganizer app = new TaskOrganizer();
        Scanner in = new Scanner(System.in);
        boolean keepRunning = true;
        while (keepRunning) {
            printMenu();
            String choiceLine = in.nextLine().trim();
            int choice;
            try { choice = Integer.parseInt(choiceLine); }
            catch (NumberFormatException nfe) { System.out.println("Invalid choice."); continue; }

            switch (choice) {
                case 1: {
                    int p = readIntInRange(in, "Enter the task's priority (0-4)", 0, 4);
                    String a = readNonEmpty(in, "Enter the task's action");
                    boolean ok = app.addTask(a, p);
                    System.out.println(ok ? "Task added." : "Duplicate or invalid task. It was not added.");
                    break;
                }
                case 2: {
                    int p = readIntInRange(in, "Enter the task's priority (0-4)", 0, 4);
                    String a = readNonEmpty(in, "Enter the task's action");
                    boolean ok = app.removeTask(a, p);
                    System.out.println(ok ? "Task removed." : "Task not found.");
                    break;
                }
                case 3: {
                    app.printAll();
                    break;
                }
                case 4: {
                    String fn = readNonEmpty(in, "Enter the file name");
                    boolean ok = app.readFromFile(fn);
                    if (!ok) System.out.println("Failed to load file.");
                    break;
                }
                case 5: {
                    String fn = readNonEmpty(in, "Enter the file name");
                    boolean ok = app.writeToFile(fn);
                    System.out.println(ok ? "Tasks written to '" + fn + "'." : "Failed to write file.");
                    break;
                }
                case 9: {
                    keepRunning = false;
                    System.out.println("Goodbye!");
                    break;
                }
                default:
                    System.out.println("Invalid choice.");
            }
        }
        in.close();
    }
}