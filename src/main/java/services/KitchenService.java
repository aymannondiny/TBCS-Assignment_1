package services;

import interfaces.KitchenHandler;
import models.Order;
import enums.OrderStatus;
import enums.OrderType;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class KitchenService implements KitchenHandler{
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm a");
    @Override
    public void prepareOrder(Order order) {
        System.out.println("\n=== Kitchen Preparation ===");
        System.out.println("Head Chef received order #"+order.getQueueNumber());
        if (order.getCustomer().getMonthlyOrderCount() >= 5)
        {
            order.markAsPriority();
            System.out.println("Marked as PRIORITY order (VIP customer)");
        }

        LocalDateTime estimatedTime = estimatePreparationTime(order);
        order.setStatus(OrderStatus.PREPARING);

        System.out.println("Assigned chefs to prepare order");

        String formattedTime = estimatedTime.format(TIME_FORMATTER);
        System.out.println("Estimated ready time: "+formattedTime);

        simulateCookingProcess(order);
        order.setStatus(OrderStatus.READY);
        System.out.println("Order #"+order.getQueueNumber()+ "is READY!");
    }

    private void simulateCookingProcess(Order order) {
        System.out.print("Cooking");

        // Simple animation
        String[] steps = {"...", "....", "....."};
        for (String step : steps) {
            System.out.print(step);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }

    @Override
    public LocalDateTime estimatePreparationTime(Order order) {
        int baseMinutes = (order.getType() == OrderType.PRIORITY)? 15:25;
        return LocalDateTime.now().plusMinutes(baseMinutes);
    }
}
