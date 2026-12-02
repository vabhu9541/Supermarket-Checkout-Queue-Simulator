import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

public class CheckoutCounter implements Runnable {
    private final int counterId;
    private final int processingCapacity;
    private final Queue<Customer> customerQueue = new ArrayDeque<>();
    private final List<Customer> processedCustomers = new ArrayList<>();
    private final AtomicInteger totalProcessed;
    private double totalSales;
    private boolean running;

    public CheckoutCounter(int counterId, int processingCapacity, AtomicInteger totalProcessed) {
        this.counterId = counterId;
        this.processingCapacity = processingCapacity;
        this.totalProcessed = totalProcessed;
    }

    // Synchronized because the queue and sales total are shared between threads.
    public synchronized void addCustomer(Customer customer) {
        customerQueue.offer(customer);
    }

    public synchronized double getEstimatedQueueTime() {
        int itemsWaiting = customerQueue.stream()
                .mapToInt(Customer::getTotalItems).sum();
        return (double) itemsWaiting / processingCapacity;
    }

    public synchronized int getQueueSize() {
        return customerQueue.size();
    }

    public int getCounterId() {
        return counterId;
    }

    public int getProcessingCapacity() {
        return processingCapacity;
    }

    @Override
    public void run() {
        running = true;
        while (true) {
            Customer customer;
            synchronized (this) {
                customer = customerQueue.poll();
            }

            if (customer == null) {
                break;
            }

            processCustomer(customer);
        }
        running = false;
    }

    private void processCustomer(Customer customer) {
        try {
            // A small delay makes the multithreaded simulation visible in the console.
            long delay = Math.max(250, (long) customer.getTotalItems() * 180);
            Thread.sleep(delay);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Counter " + counterId + " was interrupted.");
            return;
        }

        synchronized (this) {
            processedCustomers.add(customer);
            totalSales += customer.getEstimatedBill();
        }
        totalProcessed.incrementAndGet();

        System.out.printf("Counter %d finished billing Customer %d (%s) - Rs. %.2f%n",
                counterId, customer.getCustomerId(), customer.getName(),
                customer.getEstimatedBill());
    }

    public synchronized List<Customer> getProcessedCustomers() {
        return new ArrayList<>(processedCustomers);
    }

    public synchronized double getTotalSales() {
        return totalSales;
    }

    public boolean isRunning() {
        return running;
    }
}
