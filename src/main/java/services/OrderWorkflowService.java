package services;

import models.*;
import enums.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class OrderWorkflowService {
    private Scanner scanner;
    private OrderService orderService;
    private KitchenService kitchenService;
    private FeedbackService feedbackService;
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm a");

    public OrderWorkflowService() {
        this.scanner = new Scanner(System.in);
        this.orderService = OrderService.getInstance();
        this.kitchenService = new KitchenService();
        this.feedbackService = new FeedbackService();
    }

    public void processOrder(Customer customer, boolean isPriorityCustomer) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PROCESSING ORDER FOR: " + customer.getName());
        System.out.println("=".repeat(50));

        try{
            Order order = orderService.createOrder(customer);
            processKitchenPreparation(order);
            DeliveryService deliveryService = processDeliveryAssignment(order, isPriorityCustomer);
            Driver driver = processDriverCheckout(order);
            processDeliveryCompletion(order);
            processCustomerFeedback(order);
            updateServingQueue(order);
            System.out.println("\n~ Order #" + order.getQueueNumber() + " completed successfully!");

        } catch (Exception e)
        {
            System.out.println("\nX Order processing failed: "+e.getMessage());
            handleOrderFailure(e);
        }
    }

    private void processKitchenPreparation(Order order) {
        System.out.println("\n--- STEP 2: KITCHEN PREPARATION ---");
        kitchenService.prepareOrder(order);

    }

    private DeliveryService processDeliveryAssignment(Order order, boolean isPriorityCustomer) {
        System.out.println("\n--- STEP 3: DELIVERY ASSIGNMENT ---");

        DeliveryService deliveryService;
        if(order.getType() == OrderType.PRIORITY || isPriorityCustomer)
        {
            deliveryService = new PriorityDeliveryService();
            System.out.println("Using PRIORITY delivery service");
        } else{
            deliveryService = new NormalDeliveryService();
            System.out.println("Using NORMAL delivery service");
        }

        deliveryService.processDelivery(order);
        return deliveryService;
    }

    private Driver processDriverCheckout(Order order) {
        System.out.println("\n--- STEP 4: DRIVER CHECKOUT ---");

        Driver driver = new Driver("George Driver", "DL123456",LocalDateTime.now().plusYears(2));

        System.out.print("Enter driver's license number checkout: ");
        String licenseInput = scanner.nextLine();

        driver.checkoutDelivery(order, licenseInput);
        return driver;
    }

    private void processDeliveryCompletion(Order order) {
        System.out.println("\n--- STEP 5: DELIVERY COMPLETION ---");
        order.setStatus(OrderStatus.DELIVERED);
        System.out.println("Order is out for delivery...");
        try{
            Thread.sleep(1000);
        } catch(InterruptedException e)
        {
            Thread.currentThread().interrupt();
        }

        System.out.println("~ Order delivered to customer!");
    }

    private void processCustomerFeedback(Order order) {
        System.out.println("\n--- STEP 6: CUSTOMER  FEEDBACK ---");
        System.out.print("Would you like to provide feedback? (yes/no): ");
        String response = scanner.nextLine().toLowerCase();
        if(response.equals("yes") || response.equals("y"))
        {
            System.out.print("Rate your order (1-5): ");
            int rating = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Any comments? (Press Enter to skip): ");
            String comments = scanner.nextLine();
            feedbackService.submitFeedback(order, rating, comments.isEmpty()? null : comments);
        }else{
            System.out.println("Feedback skipped.");
        }
    }

    private void updateServingQueue(Order order) {
        System.out.println("\n--- STEP 7: QUEUE UPDATE ---");
        orderService.updateCurrentServingOrder(order.getQueueNumber() + 1);
    }

    private void handleOrderFailure(Exception e) {
        System.out.println("\n Order Failure Details: ");
        System.out.println("Error: "+e.getClass().getSimpleName());
        System.out.println("Message: "+e.getMessage());
        System.out.println("\nCustomer has been notified.");
    }

    public void testInvalidDriverScenario(Customer customer) {
        System.out.println("\n"+"=".repeat(50));
        System.out.println("TESTING INVALID DRIVER SCENARIO");
        System.out.println("=".repeat(50));

        try{
            Order order = orderService.createOrder(customer);
            kitchenService.prepareOrder(order);

            DeliveryService deliveryService = new NormalDeliveryService();
            deliveryService.processDelivery(order);

            Driver expiredDriver = new Driver("Mr Expired", "DL999999", LocalDateTime.now().minusDays(1));
            System.out.println("\nAttempting checkout with expired license...");
            expiredDriver.checkoutDelivery(order,"DL999999");

        }catch(Exception e)
        {
            System.out.println("Correct caught error: "+e.getMessage());
        }
    }

    public void testInvalidFeedbackScenario(Customer customer) {
        System.out.println("\n"+"=".repeat(50));
        System.out.println("TESTING INVALID FEEDBACK SCENARIO");
        System.out.println("=".repeat(50));

        try{
            Order order = orderService.createOrder(customer);
            System.out.println("\nAttempting to give feedback for undelivered order...");
            feedbackService.submitFeedback(order, 5,"Great!");
        }catch(Exception e){
            System.out.println("Correct caught error: "+e.getMessage());
        }
    }

    public void processBulkOrders(Customer[] customers, boolean[] priorityFlags)
    {
        System.out.println("\n"+"=".repeat(50));
        System.out.println("PROCESSING BULK ORDERS");
        System.out.println("=".repeat(50));
        for(int i = 0; i < customers.length; i++)
        {
            System.out.println("\n Processing Order "+(i+1)+" of "+customers.length);
            processOrder(customers[i], priorityFlags[i]);
        }

        System.out.println("\n All "+customers.length+" orders processed!");
    }

    public void close()
    {
        if(scanner != null)
        {
            scanner.close();
        }
    }
}
