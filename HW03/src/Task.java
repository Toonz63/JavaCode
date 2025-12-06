// Phoenix Toon
public class Task {
    private String action; 
    private int priority;  
    public static final String DEF_ACTION = "none";// simple non-null String, default "none"
    public static final int DEF_PRIORITY = 4;// 0..4 inclusive, default 4
    public Task() {
        this.action = DEF_ACTION;
        this.priority = DEF_PRIORITY;
    }
    public Task(String action, int priority) {
        setAction(action);
        setPriority(priority);
    }
    public String getAction() { return action; }
    public int getPriority() { return priority; }
    public void setAction(String action) {
        if (action == null || action.trim().isEmpty()) this.action = DEF_ACTION;
        else this.action = action.trim();
    }
    public void setPriority(int priority) {
        if (priority < 0 || priority > 4) this.priority = DEF_PRIORITY;
        else this.priority = priority;
    }
    public boolean equals(Object o) {
        if (!(o instanceof Task)) return false;
        Task other = (Task)o;
        return this.priority == other.priority &&
               this.action.equalsIgnoreCase(other.action);
    }
    public String toString() {
        return "[Task] Priority: " + priority + " Task: " + action;
    }
}