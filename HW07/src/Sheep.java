// Phoenix Toon
public class Sheep implements Comparable<Sheep> {
    public final String name;
    public final int shearTime;
    public final int arrival;
    public Sheep(String name, int shearTime, int arrival) {
        this.name = name;
        this.shearTime = shearTime;
        this.arrival = arrival;
    }
    // For the WAIT HEAP: smaller shear time first, then alphabetical by name
    public int compareTo(Sheep other) {
        if (this.shearTime != other.shearTime)
            return Integer.compare(this.shearTime, other.shearTime);
        return this.name.compareToIgnoreCase(other.name);
    }
    public String toString() {
        return "Name: " + name + ", Shear Time: " + shearTime + ", Arrival Time: " + arrival;
    }
}