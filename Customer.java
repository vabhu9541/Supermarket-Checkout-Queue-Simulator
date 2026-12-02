import java.util.LinkedHashMap;
import java.util.Map;

public class Customer {
    private final int customerId;
    private final String name;
    private final Map<Product, Integer> basket = new LinkedHashMap<>();
    private CheckoutCounter assignedCounter;
    private double estimatedBill;
    private double estimatedWaitingTime;

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public void addProduct(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        basket.put(product, basket.getOrDefault(product, 0) + quantity);
        calculateBill();
    }

    private void calculateBill() {
        estimatedBill = basket.entrySet().stream()
                .mapToDouble(entry -> entry.getKey().getPrice() * entry.getValue())
                .sum();
    }

    public int getTotalItems() {
        return basket.values().stream().mapToInt(Integer::intValue).sum();
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public double getEstimatedBill() {
        return estimatedBill;
    }

    public double getEstimatedWaitingTime() {
        return estimatedWaitingTime;
    }
                       
    public void setEstimatedWaitingTime(double time) {
        estimatedWaitingTime = time;
    }


    public void setAssignedCounter(CheckoutCounter counter) {
        assignedCounter = counter;
    }

    public CheckoutCounter getAssignedCounter() {
        return assignedCounter;
    }
    

    public String getBasketSummary() {       return basket.entrySet().stream()
                .map(entry -> entry.getKey().getName() + " x " + entry.getValue())
                .reduce((first, second) -> first + ", " + second)
                .orElse("Empty basket");
    }
}

