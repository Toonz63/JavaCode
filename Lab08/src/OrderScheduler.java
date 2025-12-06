// Phoenix Toon
public class OrderScheduler {
    // ---- Instance Variables ----
    private MinHeap<Order> orders;    // waiting orders (priority = shortest cook time)
    private Order currentOrder;       // the one currently cooking (not in heap)
    private int currentMinute;        // simulation minute
    private int totalOrders;          // number of orders ever added
    private double summedWaitingTimes; // sum of each order's waiting time
    // ---- Constructor ----
    public OrderScheduler() {
        orders = new MinHeap<Order>();
        currentOrder = null;
        currentMinute = 0;
        totalOrders = 0;
        summedWaitingTimes = 0.0;
    }
    // Add an order: if no current order, start cooking immediately; else push to heap
    public void addOrder(Order o) {
        if (o == null) return;
        totalOrders++;
        if (currentOrder == null) {
            currentOrder = o;
        } else {
            orders.add(o);
        }
    }
    // Advance one simulated minute, cook current, if finished: record waiting time and pull next
    public void advanceOneMinute() {
        currentMinute++;
        // Nothing to do if there isn't a current order (shouldn't happen in this driver flow)
        if (currentOrder == null) return;
        // Cook current order
        currentOrder.cookForOneMinute();
        // If it finishes now, compute waiting time and swap in the next shortest
        if (currentOrder.isDone()) {
            // Waiting time = finish time - arrival time
            // (This equals turnaround time in this simple model)
            summedWaitingTimes += (currentMinute - currentOrder.getArrivalTime());
            // Get next order from heap (shortest cooking time)
            currentOrder = orders.remove();
        }
    }
    // Are we fully done? (no current order AND no waiting orders)
    public boolean isDone() {
        return currentOrder == null && (orders == null || orders.peek() == null);
    }
    // Average waiting time = sum(wait times) / total orders
    public double getAverageWaitingTime() {
        if (totalOrders == 0) return 0.0;
        // Round to one decimal like the example (optional)
        double avg = summedWaitingTimes / totalOrders;
        return Math.round(avg * 10.0) / 10.0;
    }
    // Used by driver to print the "Currently Cooking" line
    public Order getCurrentOrder() {
        return currentOrder;
    }
    // (Optional helpers for testing)
    public int getCurrentMinute() { return currentMinute; }
    public int getTotalOrders() { return totalOrders; }
}