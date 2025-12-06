// Phoenix Toon
// BACK END
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
public class RobotEngine {
    // === Public API ===
    // Runs a full simulation and prints exactly like the examples.
    public static void runSimulation(String boardFile, String commandsFile, PrintStream out) throws IOException {
        Board board = Board.fromFile(boardFile);
        ArrayQueue<Direction> cmds = CommandReader.readCommands(commandsFile);
        // Robot starts at (0,0)
        int r = 0, c = 0;
        board.printWithRobot(out, r, c, ROBOT_CHAR); // initial board show
        out.println("Simulation begin");
        out.println();
        int step = 0;
        boolean crashed = false;
        while (!cmds.isEmpty()) {
            Direction d = cmds.dequeue();
            // Print label BEFORE moving (matches examples)
            out.println("Command " + step);
            int nr = r, nc = c;
            switch (d) {
                case UP:    nr = r - 1; break;
                case DOWN:  nr = r + 1; break;
                case LEFT:  nc = c - 1; break;
                case RIGHT: nc = c + 1; break;
            }
            // Check bounds/obstacles
            if (!board.inBounds(nr, nc) || board.isObstacle(nr, nc)) {
                out.println("CRASH!");
                out.println();
                crashed = true;
                break;
            }
            // Move and print board
            r = nr; c = nc;
            board.printWithRobot(out, r, c, ROBOT_CHAR);
            step++;
        }
        out.println("Simulation end");
        out.println();
    }
    private static final char ROBOT_CHAR = 'O'; //player
    // queue 
    public static class ArrayQueue<T> {
        private T[] data;
        private int head; // front index
        private int tail; // next write position
        private int size;
        @SuppressWarnings("unchecked")
        public ArrayQueue(int capacity) {
            if (capacity < 1)
            	capacity = 4;
            data = (T[]) new Object[capacity];
            head = 0;
            tail = 0;
            size = 0;
        }
        public ArrayQueue() { this(16); }
        public boolean isEmpty() { return size == 0; }
        public int size() { return size; }
        public void enqueue(T v) {
            if (size == data.length)
            	grow();
            data[tail] = v;
            tail = (tail + 1) % data.length;
            size++;
        }
        public T dequeue() {
            if (size == 0)
            	return null;
            T out = data[head];
            data[head] = null;
            head = (head + 1) % data.length;
            size--;
            return out;
        }
        public T peek() {
            if (size == 0)
            	return null;
            return data[head];
        }
        @SuppressWarnings("unchecked")
        private void grow() {
            int newCap = Math.max(4, data.length * 2);
            T[] nd = (T[]) new Object[newCap];
            for (int i = 0; i < size; i++) {
                nd[i] = data[(head + i) % data.length];
            }
            data = nd;
            head = 0;
            tail = size;
        }
    }
    public enum Direction {
        UP, DOWN, LEFT, RIGHT;
        public static Direction fromLine(String line) {
            if (line == null) return null;
            String s = line.trim().toLowerCase();
            switch (s) {
                case "move up":    return UP;
                case "move down":  return DOWN;
                case "move left":  return LEFT;
                case "move right": return RIGHT;
                default:           return null; // invalid -> ignored
            }
        }
    }
    // Board loader/renderer: reads only '_' and 'X', keeps a char[][]
    public static class Board {
        private final char[][] grid;
        public Board(char[][] grid) {
            this.grid = grid;
        }
        public int rows() { return grid.length; }
        public int cols() { return grid.length == 0 ? 0 : grid[0].length; }
        public boolean inBounds(int r, int c) {
            return r >= 0 && r < rows() && c >= 0 && c < cols();
        }
        public boolean isObstacle(int r, int c) {
            return grid[r][c] == 'X';
        }
        public void printWithRobot(PrintStream out, int rr, int cc, char robotChar) {
            for (int r = 0; r < rows(); r++) {
                StringBuilder sb = new StringBuilder(cols());
                for (int c = 0; c < cols(); c++) {
                    if (r == rr && c == cc)
                    	sb.append(robotChar);
                    else sb.append(grid[r][c]);
                }
                out.println(sb.toString());
            }
            out.println(); // blank line like examples
        }
        public static Board fromFile(String filename) throws IOException {
            try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
                // Read all lines into a resizable String[]
                String[] lines = new String[128];
                int count = 0;
                String line;
                while ((line = br.readLine()) != null) {
                    if (count == lines.length) {
                        String[] nl = new String[lines.length * 2];
                        for (int i = 0; i < lines.length; i++) nl[i] = lines[i];
                        lines = nl;
                    }
                    lines[count++] = line;
                }
                if (count == 0) 
                	throw new IOException("Board file is empty.");
                int cols = lines[0].length();
                if (cols == 0) 
                	throw new IOException("Board has zero width.");
                // Validate rectangle
                for (int i = 1; i < count; i++) {
                    if (lines[i].length() != cols) {
                        throw new IOException("Board is not rectangular at line " + i);
                    }
                }
                char[][] grid = new char[count][cols];
                for (int r = 0; r < count; r++) {
                    String row = lines[r];
                    for (int c = 0; c < cols; c++) {
                        char ch = row.charAt(c);
                        if (ch != '_' && ch != 'X') {
                            throw new IOException("Invalid board char '" + ch + "' at (" + r + "," + c + ")");
                        }
                        grid[r][c] = ch;
                    }
                }
                return new Board(grid);
            }
        }
    }
    // Reads the command file into an ArrayQueue<Direction>, ignoring invalid lines.
    public static class CommandReader {
        public static ArrayQueue<Direction> readCommands(String filename) throws IOException {
            ArrayQueue<Direction> q = new ArrayQueue<>(32);
            try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = br.readLine()) != null) {
                    Direction d = Direction.fromLine(line);
                    if (d != null) q.enqueue(d);
                }
            }
            return q;
        }
    }
}