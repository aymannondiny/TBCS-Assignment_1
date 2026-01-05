package services;

import interfaces.OrderProcessor;
import models.Customer;
import models.Order;
import models.OrderItem;
import enums.MenuItem;
import java.util.List;
import java.util.Scanner;

public class OrderService implements OrderProcessor {
    private static OrderService instance;
    private int currentServingOrder = 1;
    private Scanner scanner;

    private OrderService () {
        scanner = new Scanner(System.in);
    }

    public static synchronized OrderService getInstance() {
        if (instance == null) {
            instance = new OrderService();
        }
        return instance;
    }

    @Override
    public Order placeOrder(Customer customer, List<String> items, double amount){
        //after modification this quality eas moved to order class

        return null;
    }

    public Order createOrder(Customer customer)
    {
        System.out.println("\n=== Create New Order ===");
        System.out.println("Customer Name: " + customer.getName());

        Order order = new Order(customer);
        boolean addingItems = true;

        while (addingItems) {
            MenuItem.displayMenu();

            System.out.print("Enter item number (1-"+MenuItem.values().length+") or 0 to finish: ");
            int choice = scanner.nextInt();
            if (choice == 0){
                addingItems = false;
                break;
            }

            if (choice < 0 || choice > MenuItem.values().length){
                System.out.println("Invalid choice! Please try again.");
                continue;
            }

            MenuItem selectedItem = MenuItem.values()[choice - 1];

            System.out.print("Enter quantity for " + selectedItem.getName() + ": ");
            int quantity = scanner.nextInt();

            if (quantity <= 0) {
                System.out.println("Quantity must be at least 1!");
                continue;
            }

            order.addItem(new OrderItem(selectedItem, quantity));
            System.out.println("Added " + quantity + " x " + selectedItem.getName());
        }

        if (customer.isRegistered()) {
            order.applyCustomerDiscount();
            customer.incrementMonthlyOrder();
        }

        order.displayOrderDetails();

        System.out.println("\nOrder #" + order.getQueueNumber() + " placed successfully!");
        System.out.println("Current serving order: #" + currentServingOrder);

        return order;
    }

    public void updateCurrentServingOrder(int orderNumber){
        this.currentServingOrder = orderNumber;
        System.out.println("Now serving order #"+currentServingOrder);
    }

    public int getCurrentServingOrder() {
        return currentServingOrder;
    }
}
