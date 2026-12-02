# JAVA-P024 – Supermarket Checkout Queue Simulator

A small Java console project that simulates customers waiting at multiple supermarket checkout counters. It is kept as a straightforward student-style project so the main concepts are easy to explain in a viva.

## Requirements covered

1. Creates checkout counters with IDs and different processing capacities.
2. Registers customers, stores their shopping baskets and calculates estimated bills.
3. Assigns each customer to the counter with the lowest estimated queue time.
4. Runs each checkout counter on its own Java thread.
5. Uses synchronization for shared queue/sales data and an `AtomicInteger` for the overall processed-customer count.
6. Prints a counter-wise report with customers, estimated waiting times and billing totals.

## Java concepts used

- **OOP:** `Product`, `Customer`, `CheckoutCounter` and `CheckoutSimulator` are separate classes.
- **Queue / Collections:** Each counter has an `ArrayDeque` queue; lists store counters and processed customers.
- **Thread and Runnable:** Each checkout counter runs as a separate thread.
- **Synchronization:** Counter queue and sales updates are protected with synchronized methods/blocks.
- **AtomicInteger:** Safely tracks the total number of customers processed by all counters.
- **Streams:** Used for bill calculation, item totals, counter selection and report sorting.

## Project files

- `Main.java` – starts the program and provides sample products/customers.
- `Product.java` – stores product name and price.
- `Customer.java` – stores the basket and calculates the bill.
- `CheckoutCounter.java` – maintains a queue and processes customers using `Runnable`.
- `CheckoutSimulator.java` – assigns customers, starts threads and prints the report.

## How to run

You need JDK 17 or later.

### Using a terminal

1. Extract the ZIP file.
2. Open a terminal in the project folder.
3. Compile all Java files:

   ```bash
   javac *.java
   ```

4. Run:

   ```bash
   java Main
   ```

### Using IntelliJ IDEA / VS Code

Open the extracted folder, make sure a JDK is selected, then run `Main.java`.

## Notes about the simulation

The waiting time is an estimate based on the number of items already assigned to a counter divided by that counter's processing capacity. A short `Thread.sleep()` is used to make the parallel checkout activity visible. It is a classroom simulation, not a real billing or time-prediction system.

## Small changes you can make

- Add more customers in `Main.java`.
- Change counter capacities in the `simulator.addCounter(...)` lines.
- Add more products and put them in customer baskets.
- Change the delay in `CheckoutCounter.java` to make checkout faster or slower.
