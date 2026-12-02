import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("       SUPERMARKET CHECKOUT SIMULATOR");
        System.out.println("==============================================");

        CheckoutSimulator simulator = new CheckoutSimulator();

        // Counter ID and processing capacity (items handled per second).
        simulator.addCounter(1, 5);
        simulator.addCounter(2, 3);
        simulator.addCounter(3, 4);

        Product milk = new Product("Milk", 58);
        Product bread = new Product("Bread", 40);
        Product rice = new Product("Rice", 75);
        Product eggs = new Product("Eggs", 6);
        Product juice = new Product("Juice", 90);
        Product soap = new Product("Soap", 35);

        List<Customer> customers = Arrays.asList(
                createCustomer(101, "Aarav", milk, 2, bread, 1, eggs, 6),
                createCustomer(102, "Meera", rice, 2, soap, 2),
                createCustomer(103, "Kabir", juice, 1, milk, 1),
                createCustomer(104, "Isha", bread, 3, eggs, 12, soap, 1),
                createCustomer(105, "Rohan", rice, 1, juice, 2, milk, 1),
                createCustomer(106, "Anaya", eggs, 6, bread, 2),
                createCustomer(107, "Vivaan", soap, 4, rice, 1)
        );

        System.out.println("\n--- Customer registration and queue assignment ---");
        for (Customer customer : customers) {
            System.out.printf("%nCustomer %d: %s | Basket: %s | Estimated bill: Rs. %.2f%n",
                    customer.getCustomerId(), customer.getName(),
                    customer.getBasketSummary(), customer.getEstimatedBill());
            simulator.registerCustomer(customer);
        }

        System.out.println("\n--- Checkout counters are now processing ---");
        simulator.startSimulation();

        simulator.printReport();
        System.out.println("\nSimulation completed successfully.");
    }

    // Helper method keeps the sample customer data easy to read.
    private static Customer createCustomer(int id, String name, Object... values) {
        Customer customer = new Customer(id, name);
        for (int i = 0; i < values.length; i += 2) {
            customer.addProduct((Product) values[i], (Integer) values[i + 1]);
        }
        return customer;
    }

}
