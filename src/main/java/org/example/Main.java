package org.example;

import models.Customer;
import services.OrderWorkflowService;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
       System.out.println("=== TasteBuds Catering System ===\n");

       OrderWorkflowService workflowService = new OrderWorkflowService();
       System.out.println("=== DEMONSTRATING ALL SCENARIOS ===\n");
       System.out.println("\n--- SCENARIO 1: First-time Customer(Unregistered) ---");
       Customer newCustomer = new Customer("Ayman New","0123456789", false);
       workflowService.processOrder(newCustomer, false);

       System.out.println("\n--- SCENARIO 2: Regular Customer (5% discount) ---");
       Customer regularCustomer = new Customer("Sarah Regular", "9876543210", true);

       for (int i = 0; i < 4; i++) {
           regularCustomer.incrementMonthlyOrder();
       }
       workflowService.processOrder(regularCustomer, false);
       System.out.println("\n--- SCENARIO 3: VIP Customer (10% discount, Priority) ---");
       Customer vipCustomer = new Customer("Mr. VIP", "5555555555", true);
       for (int i = 0; i < 6; i++) {
           vipCustomer.incrementMonthlyOrder();
       }
       workflowService.processOrder(vipCustomer, true);

        System.out.println("\n--- SCENARIO 4: Driver with Invalid License ---");
        Customer customer4 = new Customer("Test Customer", "1111111111", true);
        workflowService.testInvalidDriverScenario(customer4);


        System.out.println("\n--- SCENARIO 5: Invalid Feedback Attempt ---");
        Customer customer5 = new Customer("Feedback Tester", "2222222222", true);
        workflowService.testInvalidFeedbackScenario(customer5);


        System.out.println("\n--- SCENARIO 6: Bulk Orders Processing ---");
        Customer[] bulkCustomers = {
                new Customer("Bulk Customer 1", "1111111111", true),
                new Customer("Bulk Customer 2", "2222222222", false),
                new Customer("Bulk Customer 3", "3333333333", true)
        };

        boolean[] priorityFlags = {true, false, true};
        workflowService.processBulkOrders(bulkCustomers, priorityFlags);


        System.out.println("\n" + "=".repeat(50));
        System.out.println("INTERACTIVE DEMO");
        System.out.println("=".repeat(50));

        System.out.print("\nDo you want to try an interactive order? (yes/no): ");
        String response = scanner.nextLine().toLowerCase();

        if (response.equals("yes") || response.equals("y")) {
            System.out.print("Enter customer name: ");
            String name = scanner.nextLine();

            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine();

            System.out.print("Is customer registered? (yes/no): ");
            String registered = scanner.nextLine().toLowerCase();

            System.out.print("Is this a priority order? (yes/no): ");
            String priority = scanner.nextLine().toLowerCase();

            Customer interactiveCustomer = new Customer(
                    name,
                    phone,
                    registered.equals("yes") || registered.equals("y")
            );

            workflowService.processOrder(
                    interactiveCustomer,
                    priority.equals("yes") || priority.equals("y")
            );
        }

        System.out.println("\n=== ALL SCENARIOS DEMONSTRATED SUCCESSFULLY ===");
        System.out.println("Thank you for using TasteBuds Catering System!");

        workflowService.close();
        scanner.close();
    }
}