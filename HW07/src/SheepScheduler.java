// Phoenix Toon
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class SheepScheduler {
    // Simple dynamic array holder
    static class SheepArray {
        private Sheep[] data = new Sheep[64];
        private int size = 0;
        public void add(Sheep s) {
            if (size == data.length) {
                Sheep[] bigger = new Sheep[data.length * 2];
                for (int i = 0; i < size; i++) bigger[i] = data[i];
                data = bigger;
            }
            data[size++] = s;
        }
        public int size() { return size; }
        public Sheep get(int i) { return data[i]; }
        public Sheep[] raw() { return data; } // may contain nulls beyond size
    }
    // Insertion sort by arrival time asc, then by name asc (stable enough for our needs)
    static void sortByArrivalThenName(Sheep[] arr, int n) {
        for (int i = 1; i < n; i++) {
            Sheep key = arr[i];
            int j = i - 1;
            while (j >= 0 && compareArrivalThenName(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    static int compareArrivalThenName(Sheep a, Sheep b) {
        if (a.arrival != b.arrival) return Integer.compare(a.arrival, b.arrival);
        return a.name.compareToIgnoreCase(b.name);
    }
    // Reads sheep file: each line as: name \t shearTime \t arrival 
    static SheepArray readFile(String filePath) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(filePath));
        SheepArray all = new SheepArray();
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("\\t");
            if (parts.length < 3) continue; // skip malformed
            String name = parts[0].trim();
            int shear = Integer.parseInt(parts[1].trim());
            int arrival = Integer.parseInt(parts[2].trim());
            all.add(new Sheep(name, shear, arrival));
        }
        sc.close();
        return all;
    }
    // Simulation: one shearer; waiting sheep prioritized by (shearTime, name)
    static void simulate(Sheep[] jobs, int n) {
        if (n == 0) {
            System.out.println("No sheep found.");
            return;
        }
        // 1) Order by arrival to drive the timeline of new arrivals
        sortByArrivalThenName(jobs, n);
        // 2) Timeline vars
        int idxNextArrival = 0;
        int currentTime = Math.max(0, jobs[0].arrival); // start at first arrival
        MinHeap<Sheep> wait = new MinHeap<>();          // prioritized by shearTime then name
        int finished = 0;
        System.out.println("=== Sheep Shearing Schedule (Priority: shortest shear time, then name) ===");
        // seed any sheep that arrive at start
        while (idxNextArrival < n && jobs[idxNextArrival].arrival <= currentTime) {
            wait.add(jobs[idxNextArrival++]);
        }
        // 3) Main loop
        while (finished < n) {
            if (wait.isEmpty()) {
                // jump time to the next arrival if nothing to do
                currentTime = jobs[idxNextArrival].arrival;
                while (idxNextArrival < n && jobs[idxNextArrival].arrival <= currentTime) {
                    wait.add(jobs[idxNextArrival++]);
                }
            }
            Sheep next = wait.remove();                   // pick highest priority (shortest, then name)
            int start = currentTime;
            int finish = start + next.shearTime;
            // Print this scheduled run immediately
            System.out.printf("Time %d–%d: %s (shear %d, arrived %d)%n",
                    start, finish, next.name, next.shearTime, next.arrival);
            // While we are busy shearing, new sheep may arrive—add any that arrive on/before finish
            while (idxNextArrival < n && jobs[idxNextArrival].arrival <= finish) {
                wait.add(jobs[idxNextArrival++]);
            }
            currentTime = finish;
            finished++;
        }
        System.out.println("=== All sheep sheared. ===");
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            while (true) {
                System.out.print("Enter sheep schedule filename (tab-delimited): ");
                String path = in.nextLine().trim();
                try {
                    SheepArray arr = readFile(path);
                    simulate(arr.raw(), arr.size());
                } catch (FileNotFoundException e) {
                    System.out.println("Could not open file: " + path);
                } catch (NumberFormatException e) {
                    System.out.println("File had a bad number. Please check formatting.");
                }
                System.out.print("Run again? (y/n): ");
                String ans = in.nextLine().trim().toLowerCase();
                if (!ans.equals("y")) break;
            }
        } finally {
            in.close();
        }
    }
}