package services;

import enums.OrderStatus;
import interfaces.DeliveryAssigner;
import models.Order;


public abstract class DeliveryService implements DeliveryAssigner {

    public final void processDelivery(Order order)
    {
        assignDelivery(order);
        scheduleVehicle(order);
        notifyDriver(order);
    }
    protected abstract void scheduleVehicle(Order order);
    protected abstract void notifyDriver(Order order);

    @Override
    public void assignDelivery(Order order)
    {
        System.out.println("\n=== Delivery Assignment ===");
        System.out.println("Delivery Manager assigning delivery for order #"+order.getQueueNumber());
        order.setStatus(OrderStatus.ASSIGNED_DELIVERY);
    }
}
