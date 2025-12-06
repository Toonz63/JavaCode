// Phoenix Toon
public class Order implements Comparable<Order> {
    // ---- Defaults ----
    private static final String DEF_STR = "none";
    private static final int DEF_COOK_TIME = 1;
    private static final int DEF_ARRIVAL = 0;
    // ---- Instance Variables ----
    private String customer;       // non-null
    private String foodOrder;      // non-null
    private int cookingTime;       // > 0
    private int arrivalTime;       // >= 0
    private int cookingTimeLeft;   // starts equal to cookingTime
    // ---- Constructors ----
    public Order() {
        // Default values
        this.customer = DEF_STR;
        this.foodOrder = DEF_STR;
        this.cookingTime = DEF_COOK_TIME;
        this.arrivalTime = DEF_ARRIVAL;
        this.cookingTimeLeft = this.cookingTime;
    }
    // Parameter order: Customer, Food Order, Cooking Time, Arrival Time
    public Order(String customer, String foodOrder, int cookingTime, int arrivalTime) {
        // Set each field if valid; otherwise fall back to defaults
        this.customer = (customer != null) ? customer : DEF_STR;
        this.foodOrder = (foodOrder != null) ? foodOrder : DEF_STR;
        this.cookingTime = (cookingTime > 0) ? cookingTime : DEF_COOK_TIME;
        this.arrivalTime = (arrivalTime >= 0) ? arrivalTime : DEF_ARRIVAL;
        // CookingTimeLeft always starts equal to CookingTime
        this.cookingTimeLeft = this.cookingTime;
    }
    // ---- Accessors ----
    public String getCustomer()       { return customer; }
    public String getFoodOrder()      { return foodOrder; }
    public int getCookingTime()       { return cookingTime; }
    public int getArrivalTime()       { return arrivalTime; }
    public int getCookingTimeLeft()   { return cookingTimeLeft; }
    // ---- Mutators (validate; if invalid, set to defaults as per spec) ----
    public void setCustomer(String customer) {
        this.customer = (customer != null) ? customer : DEF_STR;
    }
    public void setFoodOrder(String foodOrder) {
        this.foodOrder = (foodOrder != null) ? foodOrder : DEF_STR;
    }
    public void setCookingTime(int cookingTime) {
        this.cookingTime = (cookingTime > 0) ? cookingTime : DEF_COOK_TIME;
        // Do NOT auto-reset cookingTimeLeft here (that could break the simulation mid-cook)
        // Keep cookingTimeLeft managed by simulation and constructor.
    }
    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = (arrivalTime >= 0) ? arrivalTime : DEF_ARRIVAL;
    }
    public void setCookingTimeLeft(int cookingTimeLeft) {
        this.cookingTimeLeft = (cookingTimeLeft >= 0) ? cookingTimeLeft : 0;
    }
    // ---- Behavior ----
    // Priority: shorter cook time first
    public int compareTo(Order o) {
        return Integer.compare(this.cookingTime, o.cookingTime);
    }
    // Cook 1 minute (never below zero)
    public void cookForOneMinute() {
        if (cookingTimeLeft > 0) cookingTimeLeft--;
    }

    public boolean isDone() {
        return cookingTimeLeft == 0;
    }

    // Per spec format
    public String toString() {
        return "Customer: " + customer + ", Order: " + foodOrder + ", Cooking Time Left: " + cookingTimeLeft;
    }
}