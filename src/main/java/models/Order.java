package models;

import enums.OrderStatus;
import enums.OrderType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order extends BaseEntity {
    private static int idCounter = 1;
    private static int orderCounter = 1;

    private final int queueNumber;
    private Customer customer;
    private List<OrderItem> orderItems;
    private double totalAmount;
    private OrderStatus status;
    private OrderType type;
    private LocalDateTime estimatedReadyTime;

    public Order(Customer customer)
    {
        super("Order", idCounter);
        idCounter++;
        this.queueNumber = orderCounter++;
        this.customer = customer;
        this.orderItems = new ArrayList<>();
        this.totalAmount = totalAmount;
        this.type = OrderType.NORMAL;
        this.status = OrderStatus.PLACED;
    }

    public void addItem(OrderItem item)
    {
        orderItems.add(item);
        calculateTotal();
    }

    public void addItems(List<OrderItem> items)
    {
        orderItems.addAll(items);
        calculateTotal();
    }

    private void calculateTotal()
    {
        totalAmount = orderItems.stream().mapToDouble(OrderItem::getSubTotal).sum();
    }

    public void applyCustomerDiscount(){
        double discount = customer.calculateDiscount();
        this.totalAmount = totalAmount*(1 - discount);
    }

    public void markAsPriority()
    {
        this.type = OrderType.PRIORITY;
    }

    public void displayOrderDetails() {
        System.out.println("\n=== ORDER DETAILS ===");
        System.out.println("Order #: " + queueNumber);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Type: " + type);
        System.out.println("\nItems:");
        System.out.println("----------------------------------------");
        for (OrderItem item : orderItems) {
            System.out.println("  " + item);
        }
        System.out.println("----------------------------------------");
        System.out.printf("Subtotal: TK %.2f\n", totalAmount);

        if (customer.isRegistered()) {
            double discount = customer.calculateDiscount();
            double discountAmount = totalAmount * discount;
            System.out.printf("Discount (%d%%): -TK %.2f\n", (int)(discount * 100), discountAmount);
            System.out.printf("Total: TK %.2f\n", totalAmount * (1 - discount));
        } else {
            System.out.printf("Total: TK %.2f\n", totalAmount);
        }
    }

    public int getQueueNumber() { return queueNumber; }
    public Customer getCustomer() { return customer; }
    public OrderType getType() { return type; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public void setEstimatedReadyTime(LocalDateTime time) { this.estimatedReadyTime = time; }
    public double getTotalAmount() { return totalAmount; }
    public List<OrderItem> getItems() { return new ArrayList<>(orderItems); }


}
