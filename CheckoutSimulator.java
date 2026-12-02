import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class CheckoutSimulator {
    private final List<CheckoutCounter> counters = new ArrayList<>();
    private final AtomicInteger totalProcessed = new AtomicInteger(0);

    public void addCounter(int counterId, int capacity) {
        counters.add(new CheckoutCounter(counterId, capacity, totalProcessed));
    }

    public void registerCustomer(Customer customer) {
        if (counters.isEmpty()) {
            throw new IllegalStateException("Please create at least one checkout counter.");
        }

        // Pick the counter with the smallest estimated queue time.
        CheckoutCounter selected = counters.stream()
                .min(Comparator.comparingDouble(CheckoutCounter::getEstimatedQueueTime))
                .orElseThrow();

        double waitingTime = selected.getEstimatedQueueTime();
        customer.setEstimatedWaitingTime(waitingTime);
        customer.setAssignedCounter(selected);
        selected.addCustomer(customer);

        System.out.printf("Customer %d assigned to Counter %d (estimated wait: %.2f sec)%n",
                customer.getCustomerId(), selected.getCounterId(), waitingTime);
    }

    public void startSimulation() {
        List<Thread> threads = new ArrayList<>();

        for (CheckoutCounter counter : counters) {
            Thread thread = new Thread(counter, "Checkout-Counter-" + counter.getCounterId());
            threads.add(thread);
            thread.start();
        }

        // Wait for all counters to finish their queues.
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                System.out.println("Simulation was interrupted.");
                return;
            }
        }
    }

    public void printReport() {
        System.out.println("\n================ CHECKOUT REPORT ================");
        for (CheckoutCounter counter : counters) {
            System.out.println("\nCounter " + counter.getCounterId()
                    + " | Capacity: " + counter.getProcessingCapacity() + " items/sec");
            List<Customer> customers = counter.getProcessedCustomers();

            if (customers.isEmpty()) {
                System.out.println("No customers processed.");
            } else {
                customers.stream()
                        .sorted(Comparator.comparingInt(Customer::getCustomerId))
                        .forEach(customer -> System.out.printf(
                                "Customer %d - %-12s | Items: %2d | Wait: %.2f sec | Bill: Rs. %.2f%n",
                                customer.getCustomerId(), customer.getName(),
                                customer.getTotalItems(), customer.getEstimatedWaitingTime(),
                                customer.getEstimatedBill()));
            

            System.out.printf("Customers processed: %d%n", customers.size());
            System.out.printf("Total billing: Rs. %.2f%n", counter.getTotalSales());
        }

        System.out.println("\nTotal customers processed across all counters: "
                + totalProcessed.get());
        System.out.println("==================================================");
    }
    }
}

