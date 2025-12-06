// Phoenix Toon
public class Game {
    private final String title;
    private final String console;
    public Game(String title, String console) {
        this.title = title == null ? "" : title.trim();
        this.console = console == null ? "" : console.trim();
    }
    public String getTitle()   { return title; }
    public String getConsole() { return console; }
    public static Game parseLine(String line) {
        if (line == null) return null;
        // Require exactly one tab and no empty fields after trim
        int tabPos = line.indexOf('\t');
        if (tabPos <= 0) return null;                           // no tab or empty title
        if (line.indexOf('\t', tabPos + 1) != -1) return null;  // more than one tab
        String title = line.substring(0, tabPos).trim();
        String console = line.substring(tabPos + 1).trim();
        if (title.isEmpty() || console.isEmpty()) return null;   // strictly reject malformed
        return new Game(title, console);
    }
    public static boolean containsIgnoreCase(String haystack, String needle) {
        if (needle == null || needle.equals("*")) return true; // wildcard handled as match-all
        if (haystack == null) return false;
        return haystack.toLowerCase().contains(needle.toLowerCase());
    }
    public boolean matches(String titleQuery, String consoleQuery) {
        boolean titleOk = (titleQuery == null || titleQuery.equals("*"))
                || containsIgnoreCase(this.title, titleQuery);
        boolean consoleOk = (consoleQuery == null || consoleQuery.equals("*"))
                || containsIgnoreCase(this.console, consoleQuery);
        return titleOk && consoleOk;
    }
    public String toString() {
        return title + "\t" + console;
    }
    public boolean equals(Object o) {
        if (!(o instanceof Game)) return false;
        Game g = (Game) o;
        return this.title.equals(g.title) && this.console.equals(g.console);
    }
    public int hashCode() {
        return (title + "\u0001" + console).hashCode();
    }
}